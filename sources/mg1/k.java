package mg1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import dw0.u0;
import ht.o0;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.LinkedList;
import jt.c1;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import wq4.gc;
import wq4.oh5;

/* loaded from: classes7.dex */
public class k implements p {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f304867a = {35, 33, 65, 77, 82, 10, 2, 35, 33};

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f304868b = {35, 33, 65, 77, 82, 10, 35, 33};

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9  */
    @Override // mg1.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(java.lang.String r10, wq4.gc r11, com.tencent.mm.storage.i8 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mg1.k.a(java.lang.String, wq4.gc, com.tencent.mm.storage.i8):int");
    }

    @Override // mg1.p
    public int b(gc gcVar, boolean z16, i8 i8Var, String str, LinkedList linkedList, HashMap map, boolean z17, long j16) throws Throwable {
        String strB = pg1.o.b(((o0) ((c1) n0.c(c1.class))).da(i8Var));
        if (x8.K0(strB)) {
            return 0;
        }
        r6 r6Var = new r6(strB);
        if (!r6Var.m()) {
            return 0;
        }
        int iZ = (int) r6Var.z();
        if (z16) {
            return iZ;
        }
        int iA = o.a(new n(strB, gcVar, linkedList, 9, z17, z17, null));
        String str2 = null;
        if (!x8.K0(i8Var.j())) {
            u0 u0Var = new u0(i8Var.j());
            String str3 = u0Var.f216728a;
            StringWriter stringWriter = new StringWriter();
            try {
                XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
                xmlSerializerNewSerializer.setOutput(stringWriter);
                xmlSerializerNewSerializer.startTag(null, "msg");
                xmlSerializerNewSerializer.startTag(null, "voicemsg");
                xmlSerializerNewSerializer.attribute(null, "length", "" + iZ);
                xmlSerializerNewSerializer.attribute(null, "endflag", "1");
                xmlSerializerNewSerializer.attribute(null, "cancelflag", "0");
                xmlSerializerNewSerializer.attribute(null, "voicelength", "" + u0Var.f216729b);
                if (!x8.K0(str3)) {
                    xmlSerializerNewSerializer.attribute(null, "fromusername", str3);
                }
                xmlSerializerNewSerializer.attribute(null, "isPlayed", u0Var.f216730c ? "1" : "0");
                xmlSerializerNewSerializer.endTag(null, "voicemsg");
                xmlSerializerNewSerializer.endTag(null, "msg");
                xmlSerializerNewSerializer.endDocument();
                stringWriter.flush();
                stringWriter.close();
                String string = stringWriter.getBuffer().toString();
                if (pg1.o.d(i8Var.V0())) {
                    string = str3 + ":\n" + string;
                }
                str2 = string;
            } catch (Exception e16) {
                m2.e("MicroMsg.BakOldItemVoice", "packetVoice xml error: " + e16.toString(), null);
            }
        }
        if (str2 == null) {
            return 0;
        }
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str2;
        oh5Var.f406578e = true;
        gcVar.f399771h = oh5Var;
        return iA + str2.length();
    }

    public final boolean c(byte[] bArr, byte[] bArr2) {
        if (x8.M0(bArr2)) {
            return false;
        }
        for (int i16 = 0; i16 < bArr.length; i16++) {
            if (bArr[i16] != bArr2[i16]) {
                return false;
            }
        }
        return true;
    }
}
