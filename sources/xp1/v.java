package xp1;

import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public abstract class v {

    /* renamed from: a */
    public static final b f425834a;

    /* renamed from: b */
    public static final s f425835b;

    /* renamed from: c */
    public static final c f425836c;

    /* renamed from: d */
    public static final j f425837d;

    /* renamed from: e */
    public static final i f425838e;

    /* renamed from: f */
    public static final ArrayList f425839f;

    static {
        b bVar = new b();
        f425834a = bVar;
        s sVar = new s();
        f425835b = sVar;
        c cVar = new c();
        f425836c = cVar;
        j jVar = new j();
        f425837d = jVar;
        f425838e = new i();
        ArrayList arrayList = new ArrayList();
        f425839f = arrayList;
        arrayList.add(bVar);
        arrayList.add(cVar);
        arrayList.add(jVar);
        arrayList.add(sVar);
    }

    public static void a(WXRTEditText wXRTEditText, m mVar, u... uVarArr) {
        for (u uVar : uVarArr) {
            if (mVar == uVar) {
                return;
            }
        }
        mVar.f(wXRTEditText, null, null);
    }

    public static void b(WXRTEditText wXRTEditText, u... uVarArr) {
        a(wXRTEditText, f425838e, uVarArr);
        a(wXRTEditText, f425836c, uVarArr);
        a(wXRTEditText, f425837d, uVarArr);
        a(wXRTEditText, f425835b, uVarArr);
    }
}
