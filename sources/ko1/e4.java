package ko1;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class e4 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f291972a;

    /* renamed from: b, reason: collision with root package name */
    public static wu0.g f291973b;

    static {
        Integer numValueOf = Integer.valueOf(R.color.if_res_0x7f06043f);
        f291972a = ph5.c1.j(new oh5.l("doc", numValueOf), new oh5.l("docx", numValueOf), new oh5.l("docm", numValueOf), new oh5.l("dot", numValueOf), new oh5.l("dotx", numValueOf), new oh5.l("dotm", numValueOf), new oh5.l("rtf", numValueOf), new oh5.l("txt", numValueOf), new oh5.l("wps", numValueOf), new oh5.l("wpt", numValueOf), new oh5.l("pages", Integer.valueOf(R.color.aho)), new oh5.l("xls", Integer.valueOf(R.color.f35671ij)), new oh5.l("xlsx", Integer.valueOf(R.color.f35671ij)), new oh5.l("xlt", Integer.valueOf(R.color.f35671ij)), new oh5.l("xltx", Integer.valueOf(R.color.f35671ij)), new oh5.l("xlsm", Integer.valueOf(R.color.f35671ij)), new oh5.l("xltm", Integer.valueOf(R.color.f35671ij)), new oh5.l("csv", Integer.valueOf(R.color.f35671ij)), new oh5.l("et", Integer.valueOf(R.color.f35671ij)), new oh5.l("ett", Integer.valueOf(R.color.f35671ij)), new oh5.l("numbers", Integer.valueOf(R.color.ahn)), new oh5.l("ppt", Integer.valueOf(R.color.f35668ih)), new oh5.l("pptx", Integer.valueOf(R.color.f35668ih)), new oh5.l("pptm", Integer.valueOf(R.color.f35668ih)), new oh5.l("ppsx", Integer.valueOf(R.color.f35668ih)), new oh5.l("ppsm", Integer.valueOf(R.color.f35668ih)), new oh5.l("pps", Integer.valueOf(R.color.f35668ih)), new oh5.l("potx", Integer.valueOf(R.color.f35668ih)), new oh5.l("potm", Integer.valueOf(R.color.f35668ih)), new oh5.l("pot", Integer.valueOf(R.color.f35668ih)), new oh5.l("dpt", Integer.valueOf(R.color.f35668ih)), new oh5.l("dps", Integer.valueOf(R.color.f35668ih)), new oh5.l("key", Integer.valueOf(R.color.ahm)), new oh5.l("pdf", Integer.valueOf(R.color.f35667ig)), new oh5.l("zip", Integer.valueOf(R.color.ahq)), new oh5.l("rar", Integer.valueOf(R.color.ahq)), new oh5.l("7z", Integer.valueOf(R.color.ahq)), new oh5.l("tar", Integer.valueOf(R.color.ahq)), new oh5.l("gz", Integer.valueOf(R.color.ahq)), new oh5.l("bz2", Integer.valueOf(R.color.ahq)), new oh5.l("xz", Integer.valueOf(R.color.ahq)), new oh5.l("mp4", Integer.valueOf(R.color.ahp)), new oh5.l("avi", Integer.valueOf(R.color.ahp)), new oh5.l("mkv", Integer.valueOf(R.color.ahp)), new oh5.l("wmv", Integer.valueOf(R.color.ahp)), new oh5.l("mov", Integer.valueOf(R.color.ahp)), new oh5.l("mp3", Integer.valueOf(R.color.ahl)), new oh5.l("m4a", Integer.valueOf(R.color.ahl)), new oh5.l("aac", Integer.valueOf(R.color.ahl)), new oh5.l("wav", Integer.valueOf(R.color.ahl)));
    }

    public static final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i16 = 0;
        int i17 = 0;
        while (it.hasNext()) {
            int iB = ((jo1.l) it.next()).b();
            if (iB != i16) {
                arrayList.add(new oh5.l(Integer.valueOf(i17), Integer.valueOf(iB)));
                i17++;
                i16 = iB;
            }
            i17++;
        }
        return arrayList;
    }
}
