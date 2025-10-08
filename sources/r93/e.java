package r93;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import wq4.dx3;
import wq4.r30;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class e extends h93.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(animateData, "animateData");
        dx3 dx3Var = new dx3();
        try {
            dx3Var.parseFrom(info.field_data);
            i40.d0 d0Var = new i40.d0();
            d0Var.f266620a = dx3Var.getString(0);
            d0Var.f266621b = dx3Var.getString(1);
            String string = dx3Var.getString(2);
            d0Var.f266622c = string != null ? new JSONObject(string).toString() : null;
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            liteAppReferrerInfo.scene = LiteAppOpenScene.STAR;
            liteAppReferrerInfo.sceneId = dx3Var.getString(0);
            String string2 = dx3Var.getString(3);
            liteAppReferrerInfo.extraData = string2 != null ? new JSONObject(string2) : null;
            d0Var.f266644y = liteAppReferrerInfo;
            r30 r30Var = new r30();
            r30Var.set(2, Boolean.TRUE);
            r30Var.set(0, animateData);
            Bundle bundle = new Bundle();
            bundle.putByteArray("key_multi_task_common_info", r30Var.toByteArray());
            bundle.putString("coverBitmapPath", com.tencent.mm.plugin.multitask.u0.f141695a.c(info));
            d0Var.f266626g = bundle;
            d0Var.f266634o = R.anim.f34573p;
            d0Var.f266635p = R.anim.f34573p;
            d0Var.f266645z = 180;
            d0Var.B = 1;
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(getContext(), d0Var, new d());
        } catch (Exception e16) {
            m2.e("LiteAppMultiTaskUIC", e16.getMessage(), null);
        }
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 28 || i16 == 29;
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
