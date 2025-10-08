package g72;

import android.content.Context;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.widget.d0;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.flow.g3;
import md2.k4;
import od2.f9;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.sq1;
import wq4.uq1;
import yc2.h0;
import yc2.i4;
import yc2.p0;
import yc2.q3;

/* loaded from: classes9.dex */
public final class w extends d0 {
    public final tb2.e H;
    public final LiveRoomController I;

    /* renamed from: J, reason: collision with root package name */
    public final int f236575J;
    public WxRecyclerView K;
    public int L;
    public final oh5.g M;
    public final oh5.g N;
    public View P;
    public View Q;
    public View R;
    public final int S;
    public final int T;
    public int U;
    public TextView V;
    public MMSwitchBtn W;
    public MMSwitchBtn X;
    public MMSwitchBtn Y;
    public SeekBar Z;

    /* renamed from: p0, reason: collision with root package name */
    public SeekBar f236576p0;

    /* renamed from: x0, reason: collision with root package name */
    public final View.OnClickListener f236577x0;

    /* renamed from: y0, reason: collision with root package name */
    public final View.OnClickListener f236578y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, tb2.e buContext, LiveRoomController baseController) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(baseController, "baseController");
        this.H = buContext;
        this.I = baseController;
        this.f236575J = 5;
        this.L = -1;
        this.M = oh5.h.a(n.f236564d);
        this.N = oh5.h.a(new m(context, this));
        this.S = -12;
        this.T = 12;
        this.f236577x0 = new o(this);
        this.f236578y0 = new p(this);
    }

    public static final void Q(w wVar, int i16, f9 f9Var, int i17, uq1 uq1Var) throws JSONException {
        wVar.getClass();
        boolean zB1 = k4.f304092a.B1();
        Context context = wVar.f111497e;
        if (zB1) {
            bv4.m mVarC = n0.c(h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.T1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            jSONObject.put("element", f9Var.f318167d);
            jSONObject.put("tab_name", context.getString(R.string.mni));
            jSONObject.put("pos", i17);
            if (uq1Var != null) {
                jSONObject.put("song_id", uq1Var.f411870d);
                jSONObject.put("song_name", uq1Var.f411871e);
                jSONObject.put("duration", uq1Var.f411874h);
                jSONObject.put("singer_mid", uq1Var.f411872f);
                jSONObject.put("singer_name", uq1Var.f411873g);
            }
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        p0 p0Var = (p0) mVarC2;
        q3 q3Var = q3.f434360k2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", i16);
        jSONObject2.put("element", f9Var.f318167d);
        jSONObject2.put("tab_name", context.getString(R.string.mni));
        jSONObject2.put("pos", i17);
        if (uq1Var != null) {
            jSONObject2.put("song_id", uq1Var.f411870d);
            jSONObject2.put("song_name", uq1Var.f411871e);
            jSONObject2.put("duration", uq1Var.f411874h);
            jSONObject2.put("singer_mid", uq1Var.f411872f);
            jSONObject2.put("singer_name", uq1Var.f411873g);
        }
        p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.rss);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.P = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rsu);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.Q = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.rt6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.R = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.rsl);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.V = (TextView) viewFindViewById4;
        k4 k4Var = k4.f304092a;
        View view = this.Q;
        if (view == null) {
            kotlin.jvm.internal.o.o("plusKeyView");
            throw null;
        }
        k4.b3(k4Var, view, 0, 0, 6, null);
        View view2 = this.P;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("minusKeyView");
            throw null;
        }
        k4.b3(k4Var, view2, 0, 0, 6, null);
        View viewFindViewById5 = rootView.findViewById(R.id.f41890rt0);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.W = (MMSwitchBtn) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.rsr);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.Y = (MMSwitchBtn) viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.rso);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.X = (MMSwitchBtn) viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.rsy);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.Z = (SeekBar) viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R.id.rsm);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f236576p0 = (SeekBar) viewFindViewById9;
        SeekBar seekBar = this.Z;
        if (seekBar == null) {
            kotlin.jvm.internal.o.o("voiceVolume");
            throw null;
        }
        seekBar.setOnSeekBarChangeListener(new g(this));
        SeekBar seekBar2 = this.f236576p0;
        if (seekBar2 == null) {
            kotlin.jvm.internal.o.o("accompanyVolume");
            throw null;
        }
        seekBar2.setOnSeekBarChangeListener(new h(this));
        View viewFindViewById10 = rootView.findViewById(R.id.rt5);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById10;
        this.K = wxRecyclerView;
        wxRecyclerView.setLayoutManager(new GridLayoutManager(this.f111497e, this.f236575J, 1, false));
        WxRecyclerView wxRecyclerView2 = this.K;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("mReverberationRv");
            throw null;
        }
        wxRecyclerView2.setAdapter((l) ((oh5.n) this.N).getValue());
        WxRecyclerView wxRecyclerView3 = this.K;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("mReverberationRv");
            throw null;
        }
        wxRecyclerView3.setVerticalScrollBarEnabled(false);
        WxRecyclerView wxRecyclerView4 = this.K;
        if (wxRecyclerView4 == null) {
            kotlin.jvm.internal.o.o("mReverberationRv");
            throw null;
        }
        wxRecyclerView4.setHasFixedSize(true);
        P();
        K(R.color.f35330a);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() throws JSONException {
        super.F();
        tb2.e eVar = this.H;
        int iC3 = ((ae2.j) eVar.a(ae2.j.class)).C3();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 2);
        jSONObject.put("sdk_type", iC3);
        MMSwitchBtn mMSwitchBtn = this.W;
        if (mMSwitchBtn == null) {
            kotlin.jvm.internal.o.o("originSwitch");
            throw null;
        }
        jSONObject.put("original_switch", mMSwitchBtn.f197967x ? 1 : 0);
        SeekBar seekBar = this.Z;
        if (seekBar == null) {
            kotlin.jvm.internal.o.o("voiceVolume");
            throw null;
        }
        jSONObject.put("human_voice", seekBar.getProgress());
        SeekBar seekBar2 = this.f236576p0;
        if (seekBar2 == null) {
            kotlin.jvm.internal.o.o("accompanyVolume");
            throw null;
        }
        jSONObject.put("accompany", seekBar2.getProgress());
        jSONObject.put("rise_fall_tones", this.U);
        MMSwitchBtn mMSwitchBtn2 = this.X;
        if (mMSwitchBtn2 == null) {
            kotlin.jvm.internal.o.o("earSwitch");
            throw null;
        }
        jSONObject.put("return_ear", mMSwitchBtn2.f197967x ? 1 : 0);
        jSONObject.put("reverb_mode", ((ae2.k) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2605p).getValue()).f2657e);
        if (k4.f304092a.B1()) {
            bv4.m mVarC = n0.c(h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.U1, jSONObject.toString(), null, 4, null);
        } else {
            int i16 = this.L;
            if (i16 != -1) {
                jSONObject.put(oa.b.SOURCE, i16);
            }
            bv4.m mVarC2 = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            p0.Ma((p0) mVarC2, q3.f434362l2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() {
        sq1 sq1Var;
        List list = (List) ((g3) ((ae2.g) this.H.a(ae2.g.class)).A).getValue();
        if (list == null || (sq1Var = (sq1) ph5.n0.X(list)) == null) {
            return;
        }
        i1 i1Var = new i1(this.f111497e, false, 1);
        i1Var.f198461i = new q(this, sq1Var);
        i1Var.f198469q = new r(this, sq1Var);
        i1Var.u();
    }

    public final LinkedList R() {
        return (LinkedList) ((oh5.n) this.M).getValue();
    }

    public final void S() {
        ((g3) ((ae2.e) this.H.a(ae2.e.class)).f2601i).i(Integer.valueOf(this.U));
        int i16 = this.U;
        if (i16 > 0) {
            TextView textView = this.V;
            if (textView == null) {
                kotlin.jvm.internal.o.o("keyText");
                throw null;
            }
            textView.setText("+" + this.U);
        } else if (i16 == 0) {
            TextView textView2 = this.V;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("keyText");
                throw null;
            }
            textView2.setText(" " + this.U);
        } else {
            TextView textView3 = this.V;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("keyText");
                throw null;
            }
            textView3.setText(String.valueOf(i16));
        }
        if (this.U <= this.S) {
            View view = this.P;
            if (view == null) {
                kotlin.jvm.internal.o.o("minusKeyView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view2 = this.P;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("minusKeyView");
                throw null;
            }
            view2.setOnClickListener(null);
        } else {
            View view3 = this.P;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("minusKeyView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view4 = this.P;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("minusKeyView");
                throw null;
            }
            view4.setOnClickListener(this.f236577x0);
        }
        if (this.U >= this.T) {
            View view5 = this.Q;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("plusKeyView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList3);
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view6 = this.Q;
            if (view6 != null) {
                view6.setOnClickListener(null);
                return;
            } else {
                kotlin.jvm.internal.o.o("plusKeyView");
                throw null;
            }
        }
        View view7 = this.Q;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("plusKeyView");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList4);
        ie0.a.d(view7, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view7.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel", "refreshKeyUI", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view8 = this.Q;
        if (view8 != null) {
            view8.setOnClickListener(this.f236578y0);
        } else {
            kotlin.jvm.internal.o.o("plusKeyView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        TextView textView = new TextView(this.f111497e);
        textView.setText(textView.getContext().getString(R.string.mo5));
        textView.setTextColor(textView.getContext().getColor(R.color.Link_100));
        textView.setTextSize(15.0f);
        sj.a(textView);
        return textView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.drr;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.mjh);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
