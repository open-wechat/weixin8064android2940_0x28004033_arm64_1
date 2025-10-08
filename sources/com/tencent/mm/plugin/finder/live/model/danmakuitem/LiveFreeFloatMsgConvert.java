package com.tencent.mm.plugin.finder.live.model.danmakuitem;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fj0.d;
import h12.f;
import ij0.i;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.l4;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import tb2.e;
import ub2.k;
import ub2.q;
import wq4.a16;
import xi0.l;
import xi0.m;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFreeFloatMsgConvert;", "Lc75/r;", "Lub2/k;", "Landroidx/lifecycle/v;", "Ltb2/e;", "buContext", "<init>", "(Ltb2/e;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveFreeFloatMsgConvert extends r implements v {

    /* renamed from: e */
    public a16 f105855e;

    /* renamed from: f */
    public s0 f105856f;

    /* renamed from: g */
    public boolean f105857g;

    /* renamed from: h */
    public final e4 f105858h;

    public LiveFreeFloatMsgConvert(e buContext) {
        o.g(buContext, "buContext");
        this.f105858h = new e4("LiveFreeFloatMsg::Timer", (d4) new q(this), true);
    }

    @Override // c75.r
    public int e() {
        return R.layout.dnz;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        String string;
        androidx.lifecycle.o lifecycle;
        String string2;
        Object next;
        k item = (k) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (o.b(next, 1)) {
                        break;
                    }
                }
            }
            if (next != null) {
                p(holder, item);
                return;
            }
        }
        this.f105856f = holder;
        a16 a16Var = (a16) item.f371841d.getCustom(5);
        this.f105855e = a16Var;
        TextView textView = (TextView) holder.n(R.id.pxj);
        Context context = holder.f20431e;
        if (a16Var == null || (string = a16Var.getString(2)) == null) {
            string = context.getResources().getString(R.string.dki);
        }
        o.d(string);
        if (textView != null && (string2 = TextUtils.ellipsize(string, textView.getPaint(), a.a(context, 51.5f), TextUtils.TruncateAt.END).toString()) != null) {
            string = string2;
        }
        StringBuilder sb6 = new StringBuilder("bindDscTip wording=");
        sb6.append(a16Var != null ? a16Var.getString(2) : null);
        sb6.append(" finalText=");
        sb6.append(string);
        m2.j("LiveFreeFloatMsgConvert", sb6.toString(), null);
        if (textView != null) {
            textView.setText(string);
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.pxh);
        if (TextUtils.isEmpty(a16Var != null ? a16Var.getString(1) : null)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(weImageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFreeFloatMsgConvert", "bindDscTip", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/StayLiveFreeFloatMsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(weImageView, "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFreeFloatMsgConvert", "bindDscTip", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/StayLiveFreeFloatMsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            p1 p1Var = p1.f319052a;
            i iVarH = p1Var.h(o1.f319036r);
            z3 z3Var = new z3(a16Var != null ? a16Var.getString(1) : null, f40.f119622f);
            d dVarE = p1Var.e();
            o.d(weImageView);
            dVarE.c(z3Var, weImageView, iVarH);
        }
        n(holder, this.f105855e);
        p(holder, item);
        o();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
            return;
        }
        m2.j("LiveFreeFloatMsgConvert", "registerLifecycleListener", null);
        lifecycle.c(this);
        lifecycle.a(this);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        TextView textView = (TextView) holder.n(R.id.pxj);
        f fVar = f.f257991a;
        if (textView != null) {
            fVar.k(textView, 17.0f, false);
        }
        TextView textView2 = (TextView) holder.n(R.id.pxi);
        if (textView2 != null) {
            fVar.k(textView2, 17.0f, false);
        }
    }

    public final void n(s0 s0Var, a16 a16Var) {
        WeImageView weImageView = s0Var != null ? (WeImageView) s0Var.n(R.id.pud) : null;
        TextView textView = s0Var != null ? (TextView) s0Var.n(R.id.pxi) : null;
        int iA = a16Var != null ? l4.a(a16Var) : 0;
        if (iA > 0) {
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            String strA = l.a(m.f423963a, iA, ":", false, false, false, 24, null);
            if (textView == null) {
                return;
            }
            textView.setText(strA);
            return;
        }
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        if (textView != null) {
            textView.setText(R.string.m36);
        }
        m2.j("LiveFreeFloatMsgConvert", "bindCountDownTip stopTimer", null);
        this.f105857g = false;
        this.f105858h.d();
    }

    public final void o() {
        a16 a16Var = this.f105855e;
        int iA = a16Var != null ? l4.a(a16Var) : 0;
        m2.j("LiveFreeFloatMsgConvert", "startCountdownTimer startedTimer=" + this.f105857g + " countDown=" + iA, null);
        if (this.f105857g || iA <= 0) {
            return;
        }
        this.f105857g = true;
        e4 e4Var = this.f105858h;
        e4Var.d();
        e4Var.c(1000L, 1000L);
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, androidx.lifecycle.m event) {
        androidx.lifecycle.o lifecycle;
        o.g(source, "source");
        o.g(event, "event");
        int i16 = ub2.o.f371846a[event.ordinal()];
        if (i16 == 1) {
            m2.j("LiveFreeFloatMsgConvert", "ON_RESUME", null);
            o();
            return;
        }
        if (i16 == 2) {
            m2.j("LiveFreeFloatMsgConvert", "ON_PAUSE", null);
            this.f105857g = false;
            this.f105858h.d();
        } else {
            if (i16 != 3) {
                return;
            }
            m2.j("LiveFreeFloatMsgConvert", "ON_DESTROY", null);
            s0 s0Var = this.f105856f;
            Context context = s0Var != null ? s0Var.f20431e : null;
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
                return;
            }
            m2.j("LiveFreeFloatMsgConvert", "unRegisterLifecycleListener", null);
            lifecycle.c(this);
        }
    }

    public final void p(s0 s0Var, k kVar) {
        m2.j("LiveFreeFloatMsgConvert", "updateSelectStatus isSelected=" + kVar.f371842e, null);
        s0Var.n(R.id.q42).setBackgroundResource(kVar.f371842e ? R.drawable.cgf : R.drawable.c49);
    }
}
