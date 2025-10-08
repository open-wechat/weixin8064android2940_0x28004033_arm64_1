package u32;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: d */
    public final /* synthetic */ AdapterView.OnItemSelectedListener f369499d;

    /* renamed from: e */
    public final /* synthetic */ w0 f369500e;

    /* renamed from: f */
    public final /* synthetic */ FinderCommentImageGalleryView f369501f;

    public u0(w0 w0Var, FinderCommentImageGalleryView finderCommentImageGalleryView) throws IllegalArgumentException {
        this.f369500e = w0Var;
        this.f369501f = finderCommentImageGalleryView;
        if (!AdapterView.OnItemSelectedListener.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(AdapterView.OnItemSelectedListener.class.getClassLoader(), new Class[]{AdapterView.OnItemSelectedListener.class}, ah0.v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.AdapterView.OnItemSelectedListener");
        }
        this.f369499d = (AdapterView.OnItemSelectedListener) objNewProxyInstance;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$onCreateViewHolder$2", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        di5.l lVar = this.f369500e.f369528m;
        FinderCommentImageGalleryView gestureGallery = this.f369501f;
        kotlin.jvm.internal.o.f(gestureGallery, "$gestureGallery");
        lVar.invoke(gestureGallery);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$onCreateViewHolder$2", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
        this.f369499d.onNothingSelected(adapterView);
    }
}
