package xg3;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Comparator;

/* loaded from: classes6.dex */
public class v implements Comparator {

    /* renamed from: d */
    public final /* synthetic */ z f423522d;

    public v(z zVar) {
        this.f423522d = zVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        u uVar = (u) obj;
        u uVar2 = (u) obj2;
        String str = uVar.f423521h;
        z zVar = this.f423522d;
        if (x8.y0(z.a(zVar, str)) && x8.y0(z.a(zVar, uVar2.f423521h))) {
            return uVar.f423521h.compareTo(uVar2.f423521h);
        }
        if (x8.y0(z.a(zVar, uVar.f423521h))) {
            return -1;
        }
        if (x8.y0(z.a(zVar, uVar2.f423521h))) {
            return 1;
        }
        return uVar.f423521h.compareTo(uVar2.f423521h);
    }
}
