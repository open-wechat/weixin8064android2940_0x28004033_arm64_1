package mq;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import kotlin.jvm.internal.o;
import vj.y9;

/* loaded from: classes7.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f306167a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f306168b;

    /* renamed from: c, reason: collision with root package name */
    public final SmileyPanel f306169c;

    public e(Context context, ViewGroup parent, boolean z16) {
        o.g(context, "context");
        o.g(parent, "parent");
        this.f306167a = context;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f306168b = frameLayout;
        parent.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setOnClickListener(new c(this));
        SmileyPanel smileyPanelC = y9.c(context, z16);
        this.f306169c = smileyPanelC;
        int i16 = ChatFooterPanel.f179466e;
        smileyPanelC.setEntranceScene(3);
        smileyPanelC.setSearchSource(6);
        smileyPanelC.setShowSmiley(false);
        smileyPanelC.setShowClose(true);
        smileyPanelC.i();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, y9.a(context));
        layoutParams.gravity = 80;
        frameLayout.addView(smileyPanelC, layoutParams);
        frameLayout.setVisibility(8);
        smileyPanelC.setVisibility(8);
        smileyPanelC.setTranslationY(layoutParams.height);
    }

    public abstract void a();
}
