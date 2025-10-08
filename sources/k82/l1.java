package k82;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f287195a;

    /* renamed from: b, reason: collision with root package name */
    public final i82.h f287196b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f287197c;

    /* renamed from: d, reason: collision with root package name */
    public final View f287198d;

    /* renamed from: e, reason: collision with root package name */
    public final PopupWindow f287199e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f287200f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f287201g;

    /* renamed from: h, reason: collision with root package name */
    public final h1 f287202h;

    /* renamed from: i, reason: collision with root package name */
    public jo1 f287203i;

    /* renamed from: j, reason: collision with root package name */
    public final RecyclerView f287204j;

    public l1(Context context, i82.h onBatchSelect, di5.a onDismiss) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onBatchSelect, "onBatchSelect");
        kotlin.jvm.internal.o.g(onDismiss, "onDismiss");
        this.f287195a = context;
        this.f287196b = onBatchSelect;
        this.f287197c = onDismiss;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aro, (ViewGroup) null);
        this.f287198d = viewInflate;
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2, true);
        this.f287199e = popupWindow;
        this.f287200f = (ImageView) viewInflate.findViewById(R.id.a4f);
        LinkedList linkedList = new LinkedList();
        this.f287201g = linkedList;
        h1 h1Var = new h1(this, linkedList);
        this.f287202h = h1Var;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.lqa);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setVerticalFadingEdgeEnabled(false);
        recyclerView.setVerticalScrollBarEnabled(false);
        recyclerView.setOverScrollMode(2);
        recyclerView.setAdapter(h1Var);
        this.f287204j = recyclerView;
        recyclerView.setBackgroundResource(R.drawable.czz);
        recyclerView.N(new i1(this));
        popupWindow.setOutsideTouchable(true);
    }
}
