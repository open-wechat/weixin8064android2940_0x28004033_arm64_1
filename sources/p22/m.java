package p22;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import ph5.c1;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class m extends z12.g {

    /* renamed from: f, reason: collision with root package name */
    public final int f323773f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.a f323774g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i16, AppCompatActivity activity, di5.a doPoiCorrectAction) {
        super(activity);
        o.g(activity, "activity");
        o.g(doPoiCorrectAction, "doPoiCorrectAction");
        this.f323773f = i16;
        this.f323774g = doPoiCorrectAction;
    }

    @Override // z12.g
    public void s() {
        kw5 kw5Var = new kw5();
        AppCompatActivity appCompatActivity = this.f441035d;
        Intent intent = appCompatActivity.getIntent();
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("key_location") : null;
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (this.f441036e == null) {
            i1 i1Var = new i1((Context) appCompatActivity, 1, false);
            this.f441036e = i1Var;
            i1Var.f198461i = new i(this, kw5Var);
            i1Var.f198469q = new j(this, kw5Var);
            i1Var.p(new k(this));
            i1 i1Var2 = this.f441036e;
            if (i1Var2 != null) {
                i1Var2.f198455e = new l(this);
            }
        }
        i1 i1Var3 = this.f441036e;
        if (i1Var3 != null) {
            i1Var3.u();
        }
    }

    public final void w(String str, String str2, Map map) {
        q22.e eVar = q22.e.f332550a;
        AppCompatActivity appCompatActivity = this.f441035d;
        Map mapA = eVar.a(appCompatActivity, appCompatActivity.getIntent());
        if (map != null) {
            mapA = c1.l(mapA, map);
        }
        ((kq1.a) ((v) n0.c(v.class))).gc(str, str2, mapA, 4, false);
    }
}
