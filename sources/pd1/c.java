package pd1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final CodingErrorAction f326637a = CodingErrorAction.REPORT;

    public static String a(ByteBuffer byteBuffer) throws md1.b {
        CharsetDecoder charsetDecoderNewDecoder = Charset.forName("UTF8").newDecoder();
        CodingErrorAction codingErrorAction = f326637a;
        charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
        charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
        try {
            byteBuffer.mark();
            String string = charsetDecoderNewDecoder.decode(byteBuffer).toString();
            byteBuffer.reset();
            return string;
        } catch (CharacterCodingException e16) {
            throw new md1.b(1007, e16);
        }
    }

    public static byte[] b(String str) {
        try {
            return str.getBytes("UTF8");
        } catch (UnsupportedEncodingException e16) {
            m2.e("MicroMsg.AppBrandNetWork.Charsetfunctions", e16.toString(), null);
            return new byte[0];
        }
    }
}
