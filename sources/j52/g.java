package j52;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import dz0.na;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f277000d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f277001e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f277002f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f277003g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f277004h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f277005i;

    public g(Intent intent, l lVar, Activity activity, int i16, DialogInterface.OnClickListener onClickListener, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f277000d = intent;
        this.f277001e = lVar;
        this.f277002f = activity;
        this.f277003g = i16;
        this.f277004h = onClickListener;
        this.f277005i = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/ChatRoomCustomUIC$initOnCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m.f277097a.b("room_live_start_create_finder", "154");
        Intent intent = this.f277000d;
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("key_create_scene", this.f277001e.C3().f277297e);
        na naVar = (na) bv4.n0.c(na.class);
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).sb(this.f277002f, intent, this.f277003g);
        DialogInterface.OnClickListener onClickListener = this.f277004h;
        if (onClickListener != null) {
            onClickListener.onClick(null, -1);
        }
        this.f277005i.z();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/ChatRoomCustomUIC$initOnCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
