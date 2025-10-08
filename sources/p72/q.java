package p72;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShellView f325629d;

    public q(ShellView shellView) {
        this.f325629d = shellView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/screenshotshare/view/ShellView$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 4);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.H1, string, 0L, null, null, null, null, null, 252, null);
        ShellView shellView = this.f325629d;
        LiveRoomController liveRoomController = shellView.f105751h;
        if (liveRoomController == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ld2.u.d(liveRoomController, null, null, new p(shellView, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/screenshotshare/view/ShellView$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
