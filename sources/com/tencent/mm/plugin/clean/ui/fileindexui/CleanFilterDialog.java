package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ie0.a;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import je0.c;
import ko1.a5;
import ko1.b5;
import ko1.c5;
import ko1.d5;
import ko1.e5;
import ko1.g5;
import ko1.h5;
import ko1.i5;
import ko1.j5;
import ko1.k5;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import wk5.i0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0019\u001a\u001b\u001c\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B#\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0014\u0010\u0018R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog;", "Landroid/widget/RelativeLayout;", "Lko1/e5;", "s", "Lko1/e5;", "getOnFilterChangeListener", "()Lko1/e5;", "setOnFilterChangeListener", "(Lko1/e5;)V", "onFilterChangeListener", "", BaseSwitches.V, "isFiltersVisible", "()Z", "setFiltersVisible", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ko1/a5", "ko1/b5", "ko1/c5", "ko1/d5", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class CleanFilterDialog extends RelativeLayout {

    /* renamed from: d */
    public final int f90364d;

    /* renamed from: e */
    public final int f90365e;

    /* renamed from: f */
    public View f90366f;

    /* renamed from: g */
    public TextView f90367g;

    /* renamed from: h */
    public TextView f90368h;

    /* renamed from: i */
    public RecyclerView f90369i;

    /* renamed from: m */
    public View f90370m;

    /* renamed from: n */
    public boolean f90371n;

    /* renamed from: o */
    public int[] f90372o;

    /* renamed from: p */
    public long[] f90373p;

    /* renamed from: q */
    public int f90374q;

    /* renamed from: r */
    public int f90375r;

    /* renamed from: s, reason: from kotlin metadata */
    public e5 onFilterChangeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanFilterDialog(Context context, AttributeSet attributeSet, int i16, int i17) throws Resources.NotFoundException {
        super(context, attributeSet, i16, i17);
        o.g(context, "context");
        this.f90364d = context.getColor(R.color.agf);
        this.f90365e = context.getColor(R.color.age);
        View.inflate(getContext(), R.layout.e0r, this);
        View viewFindViewById = findViewById(R.id.txl);
        View viewFindViewById2 = findViewById(R.id.q4y);
        View viewFindViewById3 = findViewById(R.id.aai);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f90366f = viewFindViewById3;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.dg);
        View viewFindViewById4 = findViewById(R.id.txm);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f90367g = (TextView) viewFindViewById4;
        WeImageView weImageView = (WeImageView) findViewById(R.id.a4f);
        View viewFindViewById5 = findViewById(R.id.svc);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f90368h = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.sv_);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f90370m = viewFindViewById6;
        View view = this.f90366f;
        if (view == null) {
            o.o("background");
            throw null;
        }
        view.setOnClickListener(new g5(viewFindViewById, this, weImageView, viewFindViewById2, animationLoadAnimation));
        findViewById(R.id.sli).setOnClickListener(new h5(this));
        View viewFindViewById7 = findViewById(R.id.e4j);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f90369i = (RecyclerView) viewFindViewById7;
        findViewById(R.id.slb).setOnClickListener(new i5(this));
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.bc);
        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(getContext(), R.anim.dc);
        findViewById(R.id.txj).setOnClickListener(new j5(viewFindViewById, this, animationLoadAnimation2, animationLoadAnimation3, weImageView));
        findViewById(R.id.sv_).setOnClickListener(new k5(viewFindViewById2, this, animationLoadAnimation2, animationLoadAnimation3));
        this.f90372o = new int[0];
        this.f90374q = -1;
        this.f90375r = -1;
    }

    public static final void a(CleanFilterDialog cleanFilterDialog, TextView textView, boolean z16) {
        if (z16) {
            textView.setTextColor(cleanFilterDialog.f90364d);
            sj.a(textView);
        } else {
            textView.setTextColor(cleanFilterDialog.f90365e);
            sj.c(textView);
        }
    }

    public static final void b(RecyclerView recyclerView, CleanFilterDialog cleanFilterDialog, List list) {
        recyclerView.setAdapter(new a5(cleanFilterDialog, list));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 2);
        gridLayoutManager.B = new d5(list);
        recyclerView.setLayoutManager(gridLayoutManager);
        Context context = recyclerView.getContext();
        o.f(context, "getContext(...)");
        recyclerView.N(new c5(context, list));
    }

    public static final void c(long[] jArr, TextView[] textViewArr, CleanFilterDialog cleanFilterDialog, Button button, TextView textView) {
        Calendar calendar = Calendar.getInstance();
        int i16 = 0;
        while (true) {
            if (i16 >= 2) {
                break;
            }
            long j16 = jArr[i16];
            TextView textView2 = textViewArr[i16];
            calendar.setTimeInMillis(j16);
            textView2.setText(cleanFilterDialog.getContext().getString(R.string.a7h, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))));
            textView2.setTextColor(cleanFilterDialog.getResources().getColor(R.color.f5));
            i16++;
        }
        long j17 = jArr[0];
        boolean z16 = j17 > 0 && jArr[1] > j17;
        button.setEnabled(z16);
        textView.setVisibility(z16 ? 8 : 0);
    }

    public final void d() {
        String strJoin;
        RecyclerView recyclerView = this.f90369i;
        if (recyclerView == null) {
            o.o("filterList");
            throw null;
        }
        c2 adapter = recyclerView.getAdapter();
        a5 a5Var = adapter instanceof a5 ? (a5) adapter : null;
        if (a5Var == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b5 b5Var : a5Var.f291832d) {
            if (b5Var.f291852c != 0 && b5Var.f291853d != 0 && b5Var.f291854e) {
                arrayList.add(b5Var.f291850a);
            }
        }
        if (arrayList.isEmpty()) {
            strJoin = "";
        } else {
            String strF = k2.f(getContext());
            o.d(strF);
            String str = "\u3001";
            if (!i0.w(strF, "zh", true) && !i0.w(strF, "ja", true)) {
                str = ", ";
            }
            strJoin = TextUtils.join(str, arrayList);
        }
        TextView textView = this.f90368h;
        if (textView == null) {
            o.o("filterText");
            throw null;
        }
        o.d(strJoin);
        textView.setText(strJoin.length() == 0 ? getContext().getString(R.string.n84) : getContext().getString(R.string.n83, strJoin));
    }

    public final e5 getOnFilterChangeListener() {
        return this.onFilterChangeListener;
    }

    public final void setFiltersVisible(boolean z16) {
        View view = this.f90370m;
        if (view == null) {
            o.o("filterBtn");
            throw null;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog", "setFiltersVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog", "setFiltersVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setOnFilterChangeListener(e5 e5Var) {
        this.onFilterChangeListener = e5Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CleanFilterDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CleanFilterDialog(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
        o.g(context, "context");
    }
}
