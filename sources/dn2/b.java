package dn2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.plugin.view.RecordTypeSelectView;
import java.util.ArrayList;
import ki3.r2;
import kotlin.jvm.internal.o;
import ui3.z;

/* loaded from: classes3.dex */
public final class b implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final RecordTypeSelectView f215085d;

    /* renamed from: e, reason: collision with root package name */
    public final z f215086e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f215087f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f215088g;

    public b(RecordTypeSelectView view, z status) {
        o.g(view, "view");
        o.g(status, "status");
        this.f215085d = view;
        this.f215086e = status;
        Context context = view.getContext();
        this.f215087f = context;
        ArrayList arrayList = new ArrayList();
        arrayList.add(is4.a.r(context, R.string.hug));
        arrayList.add(is4.a.r(context, R.string.huf));
        view.f123018e.addAll(arrayList);
        view.f123020g.notifyDataSetChanged();
        view.setSelectChangeListener(new a(this));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (i16 == 0) {
            kw4.a.b(this.f215085d, 0.0f, 0L, null, 7, null);
        } else {
            kw4.a.c(this.f215085d, 0, 0L, null, 7, null);
        }
    }
}
