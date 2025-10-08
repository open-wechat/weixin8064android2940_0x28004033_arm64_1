package oc2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.viewmodel.i5;
import java.util.ArrayList;
import org.json.JSONException;
import y62.t9;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f317839d;

    public d(f fVar) {
        this.f317839d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        i5 i5Var;
        t9 t9Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveGuideAnchorWriteTopicPanel$openPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f317839d;
        LiveRoomController liveRoomController = fVar.f317841h;
        if (liveRoomController != null && (t9Var = (t9) liveRoomController.controller(t9.class)) != null) {
            t9.N3(t9Var, 2, null, null, null, 14, null);
        }
        LiveRoomController liveRoomController2 = fVar.f317841h;
        if (liveRoomController2 != null && (i5Var = (i5) liveRoomController2.controller(i5.class)) != null) {
            i5Var.P3(3);
        }
        fVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveGuideAnchorWriteTopicPanel$openPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
