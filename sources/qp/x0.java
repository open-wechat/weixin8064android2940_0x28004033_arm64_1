package qp;

import android.util.Base64;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.SmileyInfo;
import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338685d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        com.tencent.mm.smiley.d1 d1VarB = com.tencent.mm.smiley.d1.b();
        synchronized (d1VarB.f182752c) {
            arrayList = new ArrayList(d1VarB.f182752c);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SmileyPanelConfigInfo smileyPanelConfigInfo = (SmileyPanelConfigInfo) it.next();
            com.tencent.mm.smiley.s1 s1VarA = com.tencent.mm.smiley.s1.f182884m.a();
            String field_key = smileyPanelConfigInfo.field_key;
            kotlin.jvm.internal.o.f(field_key, "field_key");
            SmileyInfo smileyInfoF = s1VarA.f(field_key);
            String strC = com.tencent.mm.smiley.g.b().c(smileyPanelConfigInfo.field_key);
            if (smileyInfoF == null) {
                int i16 = smileyPanelConfigInfo.field_key.codePoints().toArray()[0];
                wk5.a.a(16);
                String string = Integer.toString(i16, 16);
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String strConcat = "\\\\u".concat(string);
                String field_key2 = smileyPanelConfigInfo.field_key;
                kotlin.jvm.internal.o.f(field_key2, "field_key");
                Charset charset = wk5.c.f393260a;
                byte[] bytes = field_key2.getBytes(charset);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                byte[] bArrEncode = Base64.encode(bytes, 0);
                kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
                new String(bArrEncode, charset);
                m2.j(this.f338685d.e, "smiley key : " + smileyPanelConfigInfo.field_key + ", " + strConcat + ", " + strC, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
