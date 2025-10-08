package my4;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bs.v;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.multitask.j0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI;
import com.tencent.mm.pluginsdk.ui.tools.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import h93.h;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import r93.c;
import rg0.j1;
import s93.d;
import tw4.u7;
import w50.i;
import w50.j;
import wq4.ao0;
import wq4.dg4;
import wq4.r30;
import wq4.yf4;
import z80.e;

/* loaded from: classes6.dex */
public final class b extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // h93.h
    public void B3(Object obj) {
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        c cVarDa;
        o.g(info, "info");
        o.g(animateData, "animateData");
        if (info.field_data != null) {
            m2.j("MicroMsg.FileMultiTaskUIC", "handleBallInfoClicked, openFile t:%s", info);
            AppCompatActivity activity = getActivity();
            if (a3.q()) {
                long j16 = ly4.b.B + 30000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ly4.b.B = jCurrentTimeMillis;
                if (j16 < jCurrentTimeMillis) {
                    j1.i();
                    ly4.b.A = j1.u().l();
                }
                if (!ly4.b.A) {
                    u7.k(activity, null);
                    return;
                }
            }
            ao0 ao0Var = new ao0();
            try {
                ao0Var.parseFrom(info.field_data);
            } catch (Throwable th6) {
                m2.e("MicroMsg.FileMultiTaskUIC", "handleMultiTaskInfoClicked", th6);
            }
            String string = ao0Var.getString(1);
            if (!w6.k(string)) {
                m2.j("MicroMsg.FileMultiTaskUIC", "handleBallInfoClicked() %s not exist", string);
                r1 r1Var = new r1(activity);
                r1Var.t("");
                r1Var.g(activity.getString(R.string.cfe));
                r1Var.a(true);
                r1Var.l(new a());
                r1Var.o();
                m mVarC = n0.c(j0.class);
                o.f(mVarC, "getService(...)");
                j0.Bd((j0) mVarC, info.field_id, info.field_type, false, 4, null);
                return;
            }
            r30 r30Var = new r30();
            r30Var.set(0, animateData);
            if (view != null) {
                e eVar = (e) n0.c(e.class);
                Context context = view.getContext();
                o.f(context, "getContext(...)");
                dg4 dg4Var = (dg4) ((y80.e) eVar).aa(context, 5);
                r30Var.set(1, dg4Var != null ? dg4Var.getString(0) : null);
            }
            r30Var.set(3, z.f51272c);
            if (ao0Var.getBoolean(0)) {
                Intent intent = new Intent();
                intent.setClassName(activity, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
                ((p1) ((l0) n0.c(l0.class))).getClass();
                d.a(intent, ao0Var);
                intent.putExtra("key_multi_task_common_info", r30Var.toByteArray());
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    extras.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 9);
                }
                intent.addFlags(268435456);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/multitask/uic/FileMultiTaskUIC", "onMultiTaskItemClick", "(Landroid/view/View;Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;Lcom/tencent/mm/protocal/protobuf/MultiTaskAnimData;Ljava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activity.startActivity((Intent) arrayList.get(0));
                ie0.a.f(activity, "com/tencent/mm/ui/chatting/multitask/uic/FileMultiTaskUIC", "onMultiTaskItemClick", "(Landroid/view/View;Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;Lcom/tencent/mm/protocal/protobuf/MultiTaskAnimData;Ljava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                String string2 = ao0Var.getString(2);
                String string3 = ao0Var.getString(3);
                String string4 = ao0Var.getString(4);
                boolean z16 = ao0Var.getBoolean(6);
                if (x8.K0(string4)) {
                    v vVar = (v) n0.c(v.class);
                    String string5 = info.E0().getString(1);
                    ((as.a) vVar).getClass();
                    f.l(0L, "", false, string, string2, string5, 9, r30Var, true);
                } else {
                    ((h4) n0.c(h4.class)).M6(activity, string, string2, string3, z16, string4);
                }
            }
            if (!(activity instanceof MiniQBReaderUI) || (cVarDa = ((j) ((i) n0.c(i.class))).da(activity)) == null) {
                return;
            }
            ((MultiTaskUIC) cVarDa).Y3(false);
        }
    }

    @Override // h93.h
    public void F3() {
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 4;
    }

    @Override // h93.h
    public void G3() {
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return super.getLayoutId();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        getRootView().findViewById(super.getLayoutId());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }
}
