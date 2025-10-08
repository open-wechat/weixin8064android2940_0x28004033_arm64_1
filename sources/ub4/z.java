package ub4;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.plugin.caption.EditorCaptionLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes7.dex */
public final class z extends LinearLayout implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public int f371997d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f371998e;

    /* renamed from: f, reason: collision with root package name */
    public final x f371999f;

    /* renamed from: g, reason: collision with root package name */
    public final z3 f372000g;

    /* renamed from: h, reason: collision with root package name */
    public di5.p f372001h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f372002i;

    /* renamed from: m, reason: collision with root package name */
    public int f372003m;

    /* renamed from: n, reason: collision with root package name */
    public int f372004n;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f372005o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        x xVar = new x(context);
        this.f371999f = xVar;
        z3 z3Var = new z3((Activity) context);
        this.f372000g = z3Var;
        LayoutInflater.from(context).inflate(R.layout.a5a, (ViewGroup) this, true);
        setBackgroundResource(R.drawable.f37708f8);
        setOrientation(1);
        View viewFindViewById = findViewById(R.id.b67);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f371998e = recyclerView;
        findViewById(R.id.f40232b60).setOnClickListener(new s(this));
        findViewById(R.id.b6e).setOnClickListener(new t(this));
        recyclerView.setLayoutManager(new EditorCaptionLayoutManager(context, 1));
        recyclerView.setAdapter(xVar);
        z3Var.f197543b = this;
        this.f372005o = new y(this, context);
    }

    public final di5.a getCancelClickListener() {
        return this.f372002i;
    }

    public final di5.p getSureClickListener() {
        return this.f372001h;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        FrameLayout.LayoutParams layoutParams;
        m2.j("MicroMsg.EditorEditCaptionView", "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        if (getVisibility() != 0 || (layoutParams = (FrameLayout.LayoutParams) getLayoutParams()) == null) {
            return;
        }
        layoutParams.bottomMargin = i16;
        setLayoutParams(layoutParams);
    }

    public final void setCancelClickListener(di5.a aVar) {
        this.f372002i = aVar;
    }

    public final void setSureClickListener(di5.p pVar) {
        this.f372001h = pVar;
    }
}
