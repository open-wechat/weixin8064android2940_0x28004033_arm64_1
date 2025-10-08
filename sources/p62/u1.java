package p62;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedHashMap;
import wq4.j47;

/* loaded from: classes3.dex */
public final class u1 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final j47 f325155d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.c6 f325156e;

    /* renamed from: f, reason: collision with root package name */
    public final WxRecyclerView f325157f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f325158g;

    /* JADX WARN: Illegal instructions before constructor call */
    public u1(Context context, AttributeSet attributeSet, int i16, k72.m controller, j47 type, int i17, kotlin.jvm.internal.i iVar) {
        attributeSet = (i17 & 2) != 0 ? null : attributeSet;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        type = (i17 & 16) != 0 ? j47.emFinderLiveGetMusicTabListType_Recommend : type;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(type, "type");
        super(context, attributeSet, i16);
        this.f325155d = type;
        LayoutInflater.from(context).inflate(R.layout.aml, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.fd8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.c6 c6Var = new com.tencent.mm.plugin.finder.live.widget.c6((ViewGroup) viewFindViewById, controller, type, s1.f325111d);
        this.f325156e = c6Var;
        WxRecyclerView wxRecyclerView = c6Var.f111411e;
        this.f325157f = wxRecyclerView;
        wxRecyclerView.setAdapter((od2.y) ((LinkedHashMap) controller.f286823o).get(type));
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        s65.a1.g(wxRecyclerView, new t1(this));
        this.f325158g = c6Var.f111412f;
    }

    public final WxRecyclerView getMusicRv() {
        return this.f325157f;
    }

    public final com.tencent.mm.plugin.finder.live.widget.c6 getMusicRvWidget() {
        return this.f325156e;
    }

    public final TextView getTvNoMusic() {
        return this.f325158g;
    }

    public final j47 getType() {
        return this.f325155d;
    }
}
