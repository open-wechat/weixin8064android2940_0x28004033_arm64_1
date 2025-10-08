package jn1;

import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastActivity f281407d;

    /* renamed from: e */
    public final /* synthetic */ int f281408e;

    public t(ScreenCastActivity screenCastActivity, int i16) {
        this.f281407d = screenCastActivity;
        this.f281408e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ScreenCastActivity.f90106r;
        ScreenCastActivity screenCastActivity = this.f281407d;
        screenCastActivity.L6();
        switch (this.f281408e) {
            case 1:
                WeImageView weImageView = screenCastActivity.f90110h;
                if (weImageView != null) {
                    weImageView.setVisibility(8);
                }
                WeImageView weImageView2 = screenCastActivity.f90111i;
                if (weImageView2 != null) {
                    weImageView2.setVisibility(0);
                }
                WeImageView weImageView3 = screenCastActivity.f90111i;
                if (weImageView3 != null) {
                    weImageView3.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.icons_outlined_wifi, Color.parseColor("#1AAD19")));
                }
                WeImageView weImageView4 = screenCastActivity.f90111i;
                if (weImageView4 != null) {
                    weImageView4.setIconColor(Color.parseColor("#1AAD19"));
                }
                ProgressBar progressBar = screenCastActivity.f90112m;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                }
                TextView textView = screenCastActivity.f90109g;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = screenCastActivity.f90109g;
                if (textView2 != null) {
                    textView2.setText(screenCastActivity.getResources().getString(R.string.awu));
                }
                Button button = screenCastActivity.f90107e;
                if (button != null) {
                    button.setVisibility(8);
                }
                View view = screenCastActivity.f90108f;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                m2.j("MicroMsg.CastReportHelper", "markScreenCastNetConnectSucc", null);
                g0.INSTANCE.B(1634L, 11L, 1L);
                break;
            case 2:
                WeImageView weImageView5 = screenCastActivity.f90110h;
                if (weImageView5 != null) {
                    weImageView5.setVisibility(0);
                }
                WeImageView weImageView6 = screenCastActivity.f90110h;
                if (weImageView6 != null) {
                    weImageView6.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.on_error_info, Color.parseColor("#FA5151")));
                }
                WeImageView weImageView7 = screenCastActivity.f90110h;
                if (weImageView7 != null) {
                    weImageView7.setIconColor(Color.parseColor("#FA5151"));
                }
                WeImageView weImageView8 = screenCastActivity.f90111i;
                if (weImageView8 != null) {
                    weImageView8.setVisibility(8);
                }
                ProgressBar progressBar2 = screenCastActivity.f90112m;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
                TextView textView3 = screenCastActivity.f90109g;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                TextView textView4 = screenCastActivity.f90109g;
                if (textView4 != null) {
                    textView4.setText(screenCastActivity.getResources().getString(R.string.awq));
                }
                Button button2 = screenCastActivity.f90107e;
                if (button2 != null) {
                    button2.setVisibility(0);
                }
                View view2 = screenCastActivity.f90108f;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                Button button3 = screenCastActivity.f90107e;
                if (button3 != null) {
                    button3.setText(screenCastActivity.getString(R.string.i2_));
                }
                m2.j("MicroMsg.CastReportHelper", "markScreenCastNetSdkConnectTimeOut", null);
                g0.INSTANCE.B(1634L, 10L, 1L);
                break;
            case 3:
                WeImageView weImageView9 = screenCastActivity.f90110h;
                if (weImageView9 != null) {
                    weImageView9.setVisibility(8);
                }
                WeImageView weImageView10 = screenCastActivity.f90111i;
                if (weImageView10 != null) {
                    weImageView10.setVisibility(0);
                }
                WeImageView weImageView11 = screenCastActivity.f90111i;
                if (weImageView11 != null) {
                    weImageView11.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.icons_outlined_wifi, Color.parseColor("#1AAD19")));
                }
                WeImageView weImageView12 = screenCastActivity.f90111i;
                if (weImageView12 != null) {
                    weImageView12.setIconColor(Color.parseColor("#1AAD19"));
                }
                ProgressBar progressBar3 = screenCastActivity.f90112m;
                if (progressBar3 != null) {
                    progressBar3.setVisibility(8);
                }
                TextView textView5 = screenCastActivity.f90109g;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = screenCastActivity.f90109g;
                if (textView6 != null) {
                    textView6.setText(screenCastActivity.getResources().getString(R.string.ibw));
                }
                Button button4 = screenCastActivity.f90107e;
                if (button4 != null) {
                    button4.setVisibility(0);
                }
                View view3 = screenCastActivity.f90108f;
                if (view3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                Button button5 = screenCastActivity.f90107e;
                if (button5 != null) {
                    button5.setText(screenCastActivity.getString(R.string.jjv));
                }
                Button button6 = screenCastActivity.f90107e;
                if (button6 != null) {
                    button6.setTextColor(screenCastActivity.getResources().getColor(R.color.a));
                }
                Button button7 = screenCastActivity.f90107e;
                if (button7 != null) {
                    button7.setBackground(screenCastActivity.getDrawable(R.drawable.jk));
                    break;
                }
                break;
            case 4:
                WeImageView weImageView13 = screenCastActivity.f90110h;
                if (weImageView13 != null) {
                    weImageView13.setVisibility(0);
                }
                WeImageView weImageView14 = screenCastActivity.f90110h;
                if (weImageView14 != null) {
                    weImageView14.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.pc_connect_succ, Color.parseColor("#1AAD19")));
                }
                WeImageView weImageView15 = screenCastActivity.f90110h;
                if (weImageView15 != null) {
                    weImageView15.setIconColor(Color.parseColor("#1AAD19"));
                }
                WeImageView weImageView16 = screenCastActivity.f90111i;
                if (weImageView16 != null) {
                    weImageView16.setVisibility(0);
                }
                WeImageView weImageView17 = screenCastActivity.f90111i;
                if (weImageView17 != null) {
                    weImageView17.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.icons_outlined_wifi, Color.parseColor("#1AAD19")));
                }
                WeImageView weImageView18 = screenCastActivity.f90111i;
                if (weImageView18 != null) {
                    weImageView18.setIconColor(Color.parseColor("#1AAD19"));
                }
                ProgressBar progressBar4 = screenCastActivity.f90112m;
                if (progressBar4 != null) {
                    progressBar4.setVisibility(8);
                }
                TextView textView7 = screenCastActivity.f90109g;
                if (textView7 != null) {
                    textView7.setVisibility(0);
                }
                TextView textView8 = screenCastActivity.f90109g;
                if (textView8 != null) {
                    textView8.setText(screenCastActivity.getResources().getString(R.string.ib9));
                }
                Button button8 = screenCastActivity.f90107e;
                if (button8 != null) {
                    button8.setVisibility(0);
                }
                View view4 = screenCastActivity.f90108f;
                if (view4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                Button button9 = screenCastActivity.f90107e;
                if (button9 != null) {
                    button9.setText(screenCastActivity.getString(R.string.jlc));
                }
                Button button10 = screenCastActivity.f90107e;
                if (button10 != null) {
                    button10.setTextColor(screenCastActivity.getResources().getColor(R.color.m));
                }
                Button button11 = screenCastActivity.f90107e;
                if (button11 != null) {
                    button11.setBackground(screenCastActivity.getDrawable(R.drawable.jy));
                    break;
                }
                break;
            case 5:
                WeImageView weImageView19 = screenCastActivity.f90110h;
                if (weImageView19 != null) {
                    weImageView19.setVisibility(0);
                }
                WeImageView weImageView20 = screenCastActivity.f90110h;
                if (weImageView20 != null) {
                    weImageView20.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.on_error_info, Color.parseColor("#FA5151")));
                }
                WeImageView weImageView21 = screenCastActivity.f90110h;
                if (weImageView21 != null) {
                    weImageView21.setIconColor(Color.parseColor("#FA5151"));
                }
                WeImageView weImageView22 = screenCastActivity.f90111i;
                if (weImageView22 != null) {
                    weImageView22.setVisibility(8);
                }
                ProgressBar progressBar5 = screenCastActivity.f90112m;
                if (progressBar5 != null) {
                    progressBar5.setVisibility(8);
                }
                TextView textView9 = screenCastActivity.f90109g;
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
                TextView textView10 = screenCastActivity.f90109g;
                if (textView10 != null) {
                    textView10.setText(screenCastActivity.getResources().getString(R.string.awo));
                }
                Button button12 = screenCastActivity.f90107e;
                if (button12 != null) {
                    button12.setVisibility(0);
                }
                View view5 = screenCastActivity.f90108f;
                if (view5 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                Button button13 = screenCastActivity.f90107e;
                if (button13 != null) {
                    button13.setText(screenCastActivity.getString(R.string.i2_));
                }
                m2.j("MicroMsg.CastReportHelper", "markScreenCastNetSdkConnectFailed", null);
                g0.INSTANCE.B(1634L, 9L, 1L);
                break;
            case 6:
                WeImageView weImageView23 = screenCastActivity.f90110h;
                if (weImageView23 != null) {
                    weImageView23.setVisibility(0);
                }
                WeImageView weImageView24 = screenCastActivity.f90110h;
                if (weImageView24 != null) {
                    weImageView24.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.on_error_info, Color.parseColor("#FA5151")));
                }
                WeImageView weImageView25 = screenCastActivity.f90110h;
                if (weImageView25 != null) {
                    weImageView25.setIconColor(Color.parseColor("#FA5151"));
                }
                WeImageView weImageView26 = screenCastActivity.f90111i;
                if (weImageView26 != null) {
                    weImageView26.setVisibility(8);
                }
                ProgressBar progressBar6 = screenCastActivity.f90112m;
                if (progressBar6 != null) {
                    progressBar6.setVisibility(8);
                }
                TextView textView11 = screenCastActivity.f90109g;
                if (textView11 != null) {
                    textView11.setVisibility(0);
                }
                TextView textView12 = screenCastActivity.f90109g;
                if (textView12 != null) {
                    textView12.setText(screenCastActivity.getResources().getString(R.string.awp));
                }
                Button button14 = screenCastActivity.f90107e;
                if (button14 != null) {
                    button14.setVisibility(8);
                }
                View view6 = screenCastActivity.f90108f;
                if (view6 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                m2.j("MicroMsg.CastReportHelper", "markScreenCastDiffNetWork", null);
                g0.INSTANCE.B(1634L, 8L, 1L);
                break;
            case 7:
                WeImageView weImageView27 = screenCastActivity.f90110h;
                if (weImageView27 != null) {
                    weImageView27.setVisibility(0);
                }
                WeImageView weImageView28 = screenCastActivity.f90110h;
                if (weImageView28 != null) {
                    weImageView28.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.on_error_info, Color.parseColor("#FA5151")));
                }
                WeImageView weImageView29 = screenCastActivity.f90110h;
                if (weImageView29 != null) {
                    weImageView29.setIconColor(Color.parseColor("#FA5151"));
                }
                WeImageView weImageView30 = screenCastActivity.f90111i;
                if (weImageView30 != null) {
                    weImageView30.setVisibility(8);
                }
                ProgressBar progressBar7 = screenCastActivity.f90112m;
                if (progressBar7 != null) {
                    progressBar7.setVisibility(8);
                }
                TextView textView13 = screenCastActivity.f90109g;
                if (textView13 != null) {
                    textView13.setVisibility(0);
                }
                TextView textView14 = screenCastActivity.f90109g;
                if (textView14 != null) {
                    textView14.setText(screenCastActivity.getResources().getString(R.string.awv));
                }
                Button button15 = screenCastActivity.f90107e;
                if (button15 != null) {
                    button15.setVisibility(0);
                }
                View view7 = screenCastActivity.f90108f;
                if (view7 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal7 = je0.c.f279565a;
                    arrayList7.add(0);
                    Collections.reverse(arrayList7);
                    ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                m2.j("MicroMsg.CastReportHelper", "markInitVideoEncoderFailed", null);
                g0.INSTANCE.B(1634L, 34L, 1L);
                Button button16 = screenCastActivity.f90107e;
                if (button16 != null) {
                    button16.setText(screenCastActivity.getString(R.string.i2a));
                }
                Button button17 = screenCastActivity.f90107e;
                if (button17 != null) {
                    button17.setOnClickListener(new r(screenCastActivity));
                    break;
                }
                break;
            case 8:
                WeImageView weImageView31 = screenCastActivity.f90110h;
                if (weImageView31 != null) {
                    weImageView31.setVisibility(0);
                }
                WeImageView weImageView32 = screenCastActivity.f90110h;
                if (weImageView32 != null) {
                    weImageView32.setImageDrawable(gk.e(screenCastActivity.getContext(), R.raw.on_error_info, Color.parseColor("#FA5151")));
                }
                WeImageView weImageView33 = screenCastActivity.f90110h;
                if (weImageView33 != null) {
                    weImageView33.setIconColor(Color.parseColor("#FA5151"));
                }
                WeImageView weImageView34 = screenCastActivity.f90111i;
                if (weImageView34 != null) {
                    weImageView34.setVisibility(8);
                }
                ProgressBar progressBar8 = screenCastActivity.f90112m;
                if (progressBar8 != null) {
                    progressBar8.setVisibility(8);
                }
                TextView textView15 = screenCastActivity.f90109g;
                if (textView15 != null) {
                    textView15.setVisibility(0);
                }
                TextView textView16 = screenCastActivity.f90109g;
                if (textView16 != null) {
                    textView16.setText(screenCastActivity.getResources().getString(R.string.aww));
                }
                Button button18 = screenCastActivity.f90107e;
                if (button18 != null) {
                    button18.setVisibility(0);
                }
                View view8 = screenCastActivity.f90108f;
                if (view8 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    ThreadLocal threadLocal8 = je0.c.f279565a;
                    arrayList8.add(0);
                    Collections.reverse(arrayList8);
                    ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(view8, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$switchIconStatus$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                m2.j("MicroMsg.CastReportHelper", "markInitVideoEncoderFailed", null);
                g0.INSTANCE.B(1634L, 34L, 1L);
                Button button19 = screenCastActivity.f90107e;
                if (button19 != null) {
                    button19.setText(screenCastActivity.getString(R.string.i2a));
                }
                Button button20 = screenCastActivity.f90107e;
                if (button20 != null) {
                    button20.setOnClickListener(new s(screenCastActivity));
                    break;
                }
                break;
        }
    }
}
