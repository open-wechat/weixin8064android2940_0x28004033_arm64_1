package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B!\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0010\u0010\u0011B\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u0010\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvCommentView;", "Landroid/widget/RelativeLayout;", "Ljb3/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setViewEventListener", "", "maxWidth", "setMaxWidth", "count", "setMaxHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/mv/ui/view/m1", "com/tencent/mm/plugin/mv/ui/view/o1", "com/tencent/mm/plugin/mv/ui/view/p1", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MusicMvCommentView extends RelativeLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final int f142845i = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f142846d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerAdapter f142847e;

    /* renamed from: f, reason: collision with root package name */
    public int f142848f;

    /* renamed from: g, reason: collision with root package name */
    public jb3.a f142849g;

    /* renamed from: h, reason: collision with root package name */
    public final ta3.b f142850h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvCommentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        this.f142846d = arrayList;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c4r, (ViewGroup) this, false);
        addView(viewInflate);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        int i17 = R.id.i4b;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewInflate, R.id.i4b);
        if (wxRecyclerView != null) {
            i17 = R.id.f42458k71;
            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewInflate, R.id.f42458k71);
            if (relativeLayout != null) {
                i17 = R.id.f42459k72;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.f42459k72);
                if (textView != null) {
                    this.f142850h = new ta3.b(frameLayout, frameLayout, wxRecyclerView, relativeLayout, textView);
                    WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.view.MusicMvCommentView$prepareViews$1
                        @Override // c75.s
                        public c75.r getItemConvert(int type) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "getItemConvert, type:" + type, null);
                            return new o1(this.this$0);
                        }
                    }, arrayList, true);
                    this.f142847e = wxRecyclerAdapter;
                    wxRecyclerView.setAdapter(wxRecyclerAdapter);
                    wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
                    wxRecyclerView.N(new t1());
                    WxRecyclerAdapter wxRecyclerAdapter2 = this.f142847e;
                    if (wxRecyclerAdapter2 == null) {
                        kotlin.jvm.internal.o.o("adapter");
                        throw null;
                    }
                    wxRecyclerAdapter2.f20416o = new u1(this);
                    wxRecyclerAdapter2.f20415n = new v1(this);
                    wxRecyclerView.f(new w1(this));
                    relativeLayout.setOnClickListener(new x1(this));
                    setTag(this);
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public static final void a(MusicMvCommentView musicMvCommentView, Boolean bool) {
        musicMvCommentView.getClass();
        boolean zB = kotlin.jvm.internal.o.b(bool, Boolean.TRUE);
        ta3.b bVar = musicMvCommentView.f142850h;
        if (zB) {
            WxRecyclerView wxRecyclerView = bVar.f362853c;
            WxRecyclerAdapter wxRecyclerAdapter = musicMvCommentView.f142847e;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            int itemCount = wxRecyclerAdapter.getItemCount() - 1;
            if (itemCount < 0) {
                itemCount = 0;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(itemCount));
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView", "commentScrollToEnd", "(Ljava/lang/Boolean;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView", "commentScrollToEnd", "(Ljava/lang/Boolean;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        } else {
            WxRecyclerView wxRecyclerView2 = bVar.f362853c;
            WxRecyclerAdapter wxRecyclerAdapter2 = musicMvCommentView.f142847e;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            int itemCount2 = wxRecyclerAdapter2.getItemCount() - 1;
            if (itemCount2 < 0) {
                itemCount2 = 0;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(itemCount2));
            Collections.reverse(arrayList2);
            ie0.a.d(wxRecyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView", "commentScrollToEnd", "(Ljava/lang/Boolean;)V", "Undefined", "scrollToPosition", "(I)V");
            wxRecyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(wxRecyclerView2, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView", "commentScrollToEnd", "(Ljava/lang/Boolean;)V", "Undefined", "scrollToPosition", "(I)V");
        }
        WxRecyclerAdapter wxRecyclerAdapter3 = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter3 != null) {
            musicMvCommentView.f142848f = wxRecyclerAdapter3.getData().size();
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    public final void b() {
        this.f142850h.f362854d.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.util.ArrayList r13) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.view.MusicMvCommentView.c(java.util.ArrayList):void");
    }

    public final void d(int i16) {
        if (i16 <= 0) {
            b();
            return;
        }
        ta3.b bVar = this.f142850h;
        bVar.f362854d.setVisibility(0);
        TextView textView = bVar.f362855e;
        String string = getContext().getResources().getString(R.string.h3w);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        textView.setText(str);
    }

    public final void setMaxHeight(int i16) {
        if (i16 >= 0) {
            ViewGroup.LayoutParams layoutParams = this.f142850h.f362852b.getLayoutParams();
            if (i16 < 3 || layoutParams.height >= getResources().getDimensionPixelOffset(R.dimen.f36480c0)) {
                return;
            }
            layoutParams.height = getResources().getDimensionPixelOffset(R.dimen.f36480c0);
        }
    }

    public final void setMaxWidth(int i16) {
        if (i16 > 0) {
            ViewGroup.LayoutParams layoutParams = this.f142850h.f362852b.getLayoutParams();
            if (i16 > 0) {
                layoutParams.width = i16;
            }
        }
    }

    public final void setViewEventListener(jb3.a listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f142849g = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMvCommentView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }
}
