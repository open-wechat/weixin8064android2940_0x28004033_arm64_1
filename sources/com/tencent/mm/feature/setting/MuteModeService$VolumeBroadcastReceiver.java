package com.tencent.mm.feature.setting;

import a55.l;
import a55.m;
import a55.n;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.x;
import com.tencent.mm.autogen.events.MuteModePlayChangeEvent;
import com.tencent.mm.plugin.setting.model.ShowMuteModeToastEvent;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g70.f;
import h70.i;
import h70.j;
import h90.p0;
import h90.t0;
import i90.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import je0.c;
import js4.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import yr.e;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/feature/setting/MuteModeService$VolumeBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MuteModeService$VolumeBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public n f63857a;

    public MuteModeService$VolumeBroadcastReceiver(WeakReference weakEventHandler) {
        o.g(weakEventHandler, "weakEventHandler");
        this.f63857a = new n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws NoSuchMethodException, SecurityException {
        Activity activity;
        int i16;
        ?? r46;
        boolean z16;
        boolean z17;
        if (context == null || intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
        m2.j("MuteModeService", "streamType:%s", Integer.valueOf(intExtra));
        if (o.b("android.media.VOLUME_CHANGED_ACTION", intent.getAction())) {
            if (intExtra == 3 || intExtra == 0) {
                int intExtra2 = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                int intExtra3 = intent.getIntExtra("android.media.EXTRA_PREV_VOLUME_STREAM_VALUE", 0);
                m2.j("MuteModeService", "VolumeBroadcastReceiver volume:%s, preVolume:%s", Integer.valueOf(intExtra2), Integer.valueOf(intExtra3));
                WeakReference weakReferenceK = x.k();
                if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                    WeakReference weakReferenceJ = x.INSTANCE.j();
                    activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
                }
                if (intExtra2 <= intExtra3 || d.h()) {
                    i16 = 29254;
                    r46 = 1;
                } else {
                    if (((f) ((j) n0.c(j.class))).ya(a3.f181960a)) {
                        i16 = 29254;
                        z16 = true;
                        if (this.f63857a == null) {
                            this.f63857a = new n();
                        }
                        n nVar = this.f63857a;
                        if ((nVar != null ? nVar.f1325d : null) == null) {
                            View viewInflate = ad.b(a3.f181960a).inflate(R.layout.djs, (ViewGroup) null);
                            o.f(viewInflate, "inflate(...)");
                            Button button = (Button) viewInflate.findViewById(R.id.kwj);
                            a aVar = (a) ((v) n0.c(v.class));
                            aVar.pe(viewInflate, "care_mode_temp_voice_hint");
                            aVar.lb(viewInflate);
                            aVar.ae(viewInflate, 32, 29254);
                            button.setOnClickListener(new p0(this));
                            View viewFindViewById = viewInflate.findViewById(R.id.ob2);
                            o.f(viewFindViewById, "findViewById(...)");
                            TextView textView = (TextView) viewFindViewById;
                            oj.p0(textView.getPaint());
                            textView.setTextSize(0, is4.a.f(a3.f181960a, R.dimen.gz) * is4.a.m(a3.f181960a));
                            View viewFindViewById2 = viewInflate.findViewById(R.id.oa_);
                            o.f(viewFindViewById2, "findViewById(...)");
                            ((TextView) viewFindViewById2).setTextSize(0, is4.a.f(a3.f181960a, R.dimen.b3) * is4.a.m(a3.f181960a));
                            button.setTextSize(0, is4.a.f(a3.f181960a, R.dimen.b3) * is4.a.m(a3.f181960a));
                            View viewFindViewById3 = viewInflate.findViewById(R.id.h5n);
                            o.f(viewFindViewById3, "findViewById(...)");
                            WeImageView weImageView = (WeImageView) viewFindViewById3;
                            ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
                            o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            layoutParams2.topMargin = lk.e(a3.f181960a, R.dimen.cn);
                            if (is4.a.E(a3.f181960a)) {
                                layoutParams2.topMargin = lk.e(a3.f181960a, R.dimen.d1);
                            }
                            layoutParams2.gravity = 48;
                            weImageView.setLayoutParams(layoutParams2);
                            this.f63857a.f1325d = viewInflate;
                        }
                        View view = this.f63857a.f1323b;
                        if (!(view != null && view.getVisibility() == 0)) {
                            m2.j("MuteModeService", "show pushBanner!!", null);
                            n nVar2 = this.f63857a;
                            Context context2 = a3.f181960a;
                            o.f(context2, "getContext(...)");
                            nVar2.getClass();
                            if (nVar2.f1322a == null) {
                                Object systemService = context2.getSystemService("window");
                                o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                                nVar2.f1322a = new a55.a((WindowManager) systemService);
                            }
                            if (nVar2.f1323b == null) {
                                nVar2.f1331j = new GestureDetector(context2, nVar2.f1332k);
                                View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.dk0, (ViewGroup) null, false);
                                nVar2.f1323b = viewInflate2;
                                nVar2.f1324c = (ViewGroup) (viewInflate2 != null ? viewInflate2.findViewById(R.id.hxy) : null);
                            }
                            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams();
                            layoutParams3.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
                            layoutParams3.flags = 2621992;
                            layoutParams3.format = -3;
                            layoutParams3.packageName = context2.getPackageName();
                            layoutParams3.gravity = 49;
                            layoutParams3.width = -1;
                            layoutParams3.height = -2;
                            ViewGroup viewGroup = nVar2.f1324c;
                            if (viewGroup != null) {
                                viewGroup.setElevation(s65.x.a(context2, 10.0f));
                                View view2 = nVar2.f1325d;
                                if (view2 != null) {
                                    ViewParent parent = view2.getParent();
                                    if (parent != null) {
                                        ((ViewGroup) parent).removeView(nVar2.f1325d);
                                    }
                                    viewGroup.addView(nVar2.f1325d);
                                }
                            }
                            kk.c("PushBanner", "initView: ", new Object[0]);
                            View view3 = nVar2.f1323b;
                            if (view3 != null) {
                                view3.setOnTouchListener(new a55.f(nVar2, view3));
                            }
                            View view4 = nVar2.f1323b;
                            if (view4 != null) {
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = c.f279565a;
                                arrayList.add(4);
                                Collections.reverse(arrayList);
                                ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/ui/widget/banner/PushBanner", "showBanner", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view4.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(view4, "com/tencent/mm/ui/widget/banner/PushBanner", "showBanner", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                ViewManager viewManager = nVar2.f1322a;
                                if (viewManager != null) {
                                    viewManager.addView(view4, layoutParams3);
                                }
                                view4.post(new l(nVar2, view4));
                            }
                            new m(nVar2).sendEmptyMessageDelayed(0, 8000L);
                        }
                    } else {
                        if (activity != null) {
                            i iVar = (i) n0.c(i.class);
                            String string = a3.f181960a.getString(R.string.lx1);
                            String strA = po4.a.a();
                            ((f) iVar).getClass();
                            i16 = 29254;
                            z17 = true;
                            RequestFloatWindowPermissionDialog.I6(activity, 38, string, null, false, true, strA);
                        } else {
                            i16 = 29254;
                            z17 = true;
                            ((e) n0.c(e.class)).C6(new ShowMuteModeToastEvent(3));
                        }
                        z16 = z17;
                    }
                    ((t0) ((q0) n0.c(q0.class))).sa(0);
                    r46 = z16;
                }
                if (intExtra2 == 0 && d.h()) {
                    m2.j("MuteModeService", "recover mute mode !!", null);
                    ((t0) ((q0) n0.c(q0.class))).fa(r46);
                    ((t0) ((q0) n0.c(q0.class))).getClass();
                    MuteModePlayChangeEvent muteModePlayChangeEvent = new MuteModePlayChangeEvent();
                    muteModePlayChangeEvent.f51859g.f213420a = false;
                    muteModePlayChangeEvent.e();
                    if (activity != null) {
                        int i17 = c4.f198366n;
                        b4 b4Var = new b4(activity);
                        b4Var.f198353c = a3.f181960a.getString(R.string.lxa);
                        b4Var.b(R.raw.icons_outlined_volume_mute);
                        b4Var.c();
                    } else {
                        ((e) n0.c(e.class)).C6(new ShowMuteModeToastEvent(r46));
                    }
                    HashMap map = new HashMap();
                    map.put("care_mode_recover_quite_state_source", Integer.valueOf((int) r46));
                    ((a) ((v) n0.c(v.class))).lc("care_mode_recover_quite_state", map, i16);
                }
            }
        }
    }
}
