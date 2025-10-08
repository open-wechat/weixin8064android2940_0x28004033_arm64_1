package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.widget.TextProgressBar;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes9.dex */
public class GameDownloadView extends FrameLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f132331i = 0;

    /* renamed from: d, reason: collision with root package name */
    public Button f132332d;

    /* renamed from: e, reason: collision with root package name */
    public TextProgressBar f132333e;

    /* renamed from: f, reason: collision with root package name */
    public s f132334f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.c0 f132335g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.game.model.z f132336h;

    public GameDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132336h = new f3(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.tencent.mm.plugin.game.model.z zVar = this.f132336h;
        Set set = com.tencent.mm.plugin.game.model.b0.f131795b;
        synchronized (set) {
            set.add(zVar);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameDownloadView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f132335g.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        s sVar = this.f132334f;
        com.tencent.mm.plugin.game.model.c0 c0Var = this.f132335g;
        sVar.a(c0Var.f131812a, c0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameDownloadView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.plugin.game.model.z zVar = this.f132336h;
        Set set = com.tencent.mm.plugin.game.model.b0.f131795b;
        synchronized (set) {
            set.remove(zVar);
            set.size();
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bfp, (ViewGroup) this, true);
        this.f132332d = (Button) viewInflate.findViewById(R.id.gkz);
        TextProgressBar textProgressBar = (TextProgressBar) viewInflate.findViewById(R.id.f41604gl1);
        this.f132333e = textProgressBar;
        textProgressBar.setTextSize(14);
        this.f132332d.setOnClickListener(this);
        this.f132333e.setOnClickListener(this);
        s sVar = new s(getContext());
        this.f132334f = sVar;
        sVar.f133291f = new c3(this);
    }

    public void setDownloadInfo(com.tencent.mm.plugin.game.model.c0 c0Var) {
        this.f132335g = c0Var;
        aw2.f.l().postToWorker(new d3(this));
        com.tencent.mm.sdk.platformtools.x3.h(new e3(this));
    }
}
