package hv2;

import bv4.n0;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes2.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xt2.d f265328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f265329e;

    public j(xt2.d dVar, String str) {
        this.f265328d = dVar;
        this.f265329e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList<xt2.g> url_lite_conf_list = this.f265328d.f427613d;
        o.f(url_lite_conf_list, "url_lite_conf_list");
        for (xt2.g gVar : url_lite_conf_list) {
            e eVar = new e();
            eVar.field_url = this.f265329e;
            xt2.e eVar2 = gVar.f427625f;
            eVar.field_appid = eVar2 != null ? eVar2.f427614d : null;
            eVar.field_path = eVar2 != null ? eVar2.f427615e : null;
            eVar.field_expire_duration = eVar2 != null ? eVar2.f427616f : 0;
            eVar.field_refresh_duration = eVar2 != null ? eVar2.f427617g : 0;
            eVar.field_wepkg_id = eVar2 != null ? eVar2.f427618h : null;
            eVar.field_updateTime = System.currentTimeMillis();
            eVar.field_hasLiteConf = gVar.f427624e;
            xt2.e eVar3 = gVar.f427625f;
            String str = eVar3 != null ? eVar3.f427618h : null;
            if (!(str == null || str.length() == 0)) {
                String[] strArr = new String[1];
                xt2.e eVar4 = gVar.f427625f;
                strArr[0] = eVar4 != null ? eVar4.f427618h : null;
                com.tencent.mm.plugin.wepkg.version.f.a(c0.d(strArr), 4);
            }
            ((f) n0.c(f.class)).rc(eVar);
        }
    }
}
