package um2;

import android.content.Intent;
import android.os.Bundle;
import b32.j1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import kotlin.jvm.internal.o;
import oq4.l;
import org.json.JSONException;
import wq4.a72;
import yo4.h;

/* loaded from: classes2.dex */
public final class b implements j1 {

    /* renamed from: d, reason: collision with root package name */
    public MMActivity f374328d;

    /* renamed from: e, reason: collision with root package name */
    public h f374329e;

    /* renamed from: f, reason: collision with root package name */
    public int f374330f;

    /* renamed from: g, reason: collision with root package name */
    public a72 f374331g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f374332h;

    /* renamed from: i, reason: collision with root package name */
    public Intent f374333i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f374334m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f374335n;

    public b() {
    }

    public b(MMActivity activity, h locView, int i16) {
        o.g(activity, "activity");
        o.g(locView, "locView");
        this.f374328d = activity;
        this.f374329e = locView;
        this.f374330f = i16;
    }

    public final h a() {
        h hVar = this.f374329e;
        if (hVar != null) {
            return hVar;
        }
        o.o("locView");
        throw null;
    }

    public final void b() {
        String string;
        String string2;
        Intent intent = new Intent();
        intent.putExtra("near_life_scene", 6);
        a72 a72Var = this.f374331g;
        intent.putExtra("get_lat", a72Var != null ? a72Var.getFloat(1) : 0.0f);
        a72 a72Var2 = this.f374331g;
        intent.putExtra("get_lng", a72Var2 != null ? a72Var2.getFloat(0) : 0.0f);
        a72 a72Var3 = this.f374331g;
        String str = "";
        if (a72Var3 == null || (string = a72Var3.getString(5)) == null) {
            string = "";
        }
        intent.putExtra("get_poi_classify_id", string);
        a72 a72Var4 = this.f374331g;
        if (a72Var4 != null && (string2 = a72Var4.getString(2)) != null) {
            str = string2;
        }
        intent.putExtra("get_city", str);
        Intent intent2 = this.f374333i;
        if (intent2 == null) {
            o.o("intent");
            throw null;
        }
        intent.putExtra("is_force_dark_mode", intent2.getBooleanExtra("is_force_dark_mode", false));
        Intent intent3 = this.f374333i;
        if (intent3 == null) {
            o.o("intent");
            throw null;
        }
        intent.putExtra("is_force_dark_mode", intent3.getBooleanExtra("is_force_dark_mode", false));
        Intent intent4 = this.f374333i;
        if (intent4 == null) {
            o.o("intent");
            throw null;
        }
        intent.putExtra("can_show_create_poi_tips", intent4.getBooleanExtra("can_show_create_poi_tips", true));
        Intent intent5 = this.f374333i;
        if (intent5 == null) {
            o.o("intent");
            throw null;
        }
        intent.putExtra("show_city", intent5.getBooleanExtra("show_city", true));
        Intent intent6 = this.f374333i;
        if (intent6 == null) {
            o.o("intent");
            throw null;
        }
        intent.putExtra("poi_show_none", intent6.getBooleanExtra("poi_show_none", true));
        MMActivity mMActivity = this.f374328d;
        if (mMActivity == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        l.n(mMActivity, "nearlife", "com.tencent.mm.plugin.nearlife.ui.CheckInLifeUI", intent, this.f374330f);
        c1.e(5, 10);
    }

    public void c(Intent intent, Bundle postData) throws JSONException {
        o.g(intent, "intent");
        o.g(postData, "postData");
        this.f374333i = intent;
        this.f374332h = postData;
        h hVarA = a();
        MMActivity mMActivity = this.f374328d;
        if (mMActivity == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        hVarA.setLocationName(mMActivity.getString(R.string.el6));
        a().setOnClickLocationListener(new a(this));
        d(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(boolean r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: um2.b.d(boolean):void");
    }

    public void e() {
        this.f374334m = false;
        this.f374335n = true;
        a().d();
    }
}
