package um0;

import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a */
    public static final r f374280a = new r();

    /* JADX WARN: Removed duplicated region for block: B:147:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x026d A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0158 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final um0.q a(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: um0.r.a(java.lang.String):um0.q");
    }

    public final void b(com.tencent.mm.plugin.sight.base.h sightEncode, q colorSpace) {
        kotlin.jvm.internal.o.g(sightEncode, "sightEncode");
        kotlin.jvm.internal.o.g(colorSpace, "colorSpace");
        int i16 = sightEncode.f152663a;
        if (i16 >= 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.add("color-range");
            int i17 = colorSpace.f374276a;
            arrayList2.add(Integer.valueOf(i17));
            arrayList.add("color-standard");
            int i18 = colorSpace.f374277b;
            arrayList2.add(Integer.valueOf(i18));
            arrayList.add("color-transfer");
            int i19 = colorSpace.f374278c;
            arrayList2.add(Integer.valueOf(i19));
            m2.j("MicroMsg.VideoColorSpaceDetector", "mediaFormatKeys:" + arrayList + ", mediaFormatValues:" + arrayList2, null);
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            arrayList3.add("color-range");
            arrayList4.add(Integer.valueOf(i17));
            arrayList3.add("color-standard");
            arrayList4.add(Integer.valueOf(i18));
            arrayList3.add("color-transfer");
            arrayList4.add(Integer.valueOf(i19));
            SightVideoJNI.setVideoFormatHeader(i16, (String[]) arrayList3.toArray(new String[0]), n0.P0(arrayList4));
        }
    }
}
