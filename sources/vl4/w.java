package vl4;

import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public abstract class w {

    /* renamed from: a */
    public static final b f384407a;

    /* renamed from: b */
    public static final f f384408b;

    /* renamed from: c */
    public static final k f384409c;

    /* renamed from: d */
    public static final c f384410d;

    /* renamed from: e */
    public static final m f384411e;

    /* renamed from: f */
    public static final i f384412f;

    /* renamed from: g */
    public static final ArrayList f384413g;

    static {
        b bVar = new b();
        f384407a = bVar;
        f fVar = new f();
        f384408b = fVar;
        k kVar = new k();
        f384409c = kVar;
        c cVar = new c();
        f384410d = cVar;
        m mVar = new m();
        f384411e = mVar;
        f384412f = new i();
        ArrayList arrayList = new ArrayList();
        f384413g = arrayList;
        arrayList.add(bVar);
        arrayList.add(fVar);
        arrayList.add(cVar);
        arrayList.add(mVar);
        arrayList.add(kVar);
    }

    public static void a(WXRTEditText wXRTEditText, p pVar, v... vVarArr) {
        for (v vVar : vVarArr) {
            if (pVar == vVar) {
                return;
            }
        }
        pVar.f(wXRTEditText, null, null);
    }

    public static void b(WXRTEditText wXRTEditText, v... vVarArr) {
        a(wXRTEditText, f384412f, vVarArr);
        a(wXRTEditText, f384410d, vVarArr);
        a(wXRTEditText, f384411e, vVarArr);
        a(wXRTEditText, f384409c, vVarArr);
    }
}
