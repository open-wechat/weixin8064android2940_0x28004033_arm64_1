package hj3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f1 extends o9.i {

    /* renamed from: n, reason: collision with root package name */
    public View f262168n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f262169o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f262170p;

    /* renamed from: q, reason: collision with root package name */
    public View f262171q;

    /* renamed from: r, reason: collision with root package name */
    public View f262172r;

    /* renamed from: s, reason: collision with root package name */
    public di5.a f262173s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f262174t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context) {
        super(context, 0);
        kotlin.jvm.internal.o.g(context, "context");
        this.f262174t = true;
        setContentView(R.layout.cwh);
    }

    @Override // o9.i, androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(134218752);
            window.clearFlags(2);
        }
        this.f262171q = findViewById(R.id.nmv);
        this.f262168n = findViewById(R.id.nmy);
        this.f262169o = (TextView) findViewById(R.id.f43343nn0);
        this.f262170p = (ImageView) findViewById(R.id.nmz);
        this.f262172r = findViewById(R.id.f43344nn1);
        if (((fi3.a) fi3.b.f229606b.a()).f229601e) {
            View view = this.f262168n;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initNotifySnsBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initNotifySnsBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = this.f262168n;
            if (view2 != null) {
                view2.setOnClickListener(new e1(this));
            }
            if (this.f262174t) {
                TextView textView = this.f262169o;
                if (textView != null) {
                    textView.setText(getContext().getResources().getString(R.string.jmf));
                }
                ImageView imageView = this.f262170p;
                if (imageView != null) {
                    imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_moment_off, getContext().getResources().getColor(R.color.BW_0_Alpha_0_9)));
                }
            } else {
                TextView textView2 = this.f262169o;
                if (textView2 != null) {
                    textView2.setText(getContext().getResources().getString(R.string.jmg));
                }
                ImageView imageView2 = this.f262170p;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_moment, getContext().getResources().getColor(R.color.BW_0_Alpha_0_9)));
                }
            }
        } else {
            View view3 = this.f262168n;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initNotifySnsBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initNotifySnsBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view4 = this.f262171q;
        if (view4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initFavoriteBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initFavoriteBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view5 = this.f262172r;
        if (view5 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initRangeBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog", "initRangeBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById = findViewById(R.id.f40673cv0);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.a9e);
        }
    }
}
