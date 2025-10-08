package vc5;

import com.qq.taf.RequestPacket;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceUtil;
import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public String f380945a = rv.f32703b;

    /* renamed from: b, reason: collision with root package name */
    public final RequestPacket f380946b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f380947c;

    public k(boolean z16) {
        RequestPacket requestPacket = new RequestPacket();
        this.f380946b = requestPacket;
        this.f380947c = new HashMap();
        new HashMap();
        requestPacket.iVersion = (short) 3;
    }

    public byte[] a() throws UnsupportedEncodingException {
        RequestPacket requestPacket = this.f380946b;
        if (requestPacket.sServantName == null) {
            requestPacket.sServantName = "";
        }
        if (requestPacket.sFuncName == null) {
            requestPacket.sFuncName = "";
        }
        JceOutputStream jceOutputStream = new JceOutputStream(0);
        jceOutputStream.setServerEncoding(this.f380945a);
        jceOutputStream.write((Map) this.f380947c, 0);
        requestPacket.sBuffer = JceUtil.getJceBufArray(jceOutputStream.getByteBuffer());
        JceOutputStream jceOutputStream2 = new JceOutputStream(0);
        jceOutputStream2.setServerEncoding(this.f380945a);
        requestPacket.writeTo(jceOutputStream2);
        byte[] jceBufArray = JceUtil.getJceBufArray(jceOutputStream2.getByteBuffer());
        int length = jceBufArray.length + 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length).put(jceBufArray).flip();
        return byteBufferAllocate.array();
    }

    public void b(String str, Object obj) throws UnsupportedEncodingException {
        if (str == null || str.startsWith(".") || obj == null || (obj instanceof Set)) {
            throw new IllegalArgumentException("wup put err");
        }
        JceOutputStream jceOutputStream = new JceOutputStream();
        jceOutputStream.setServerEncoding(this.f380945a);
        jceOutputStream.write(obj, 0);
        this.f380947c.put(str, JceUtil.getJceBufArray(jceOutputStream.getByteBuffer()));
    }
}
