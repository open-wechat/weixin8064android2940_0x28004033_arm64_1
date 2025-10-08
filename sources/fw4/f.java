package fw4;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public class f extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f233941d;

    /* renamed from: e, reason: collision with root package name */
    public final int f233942e;

    /* renamed from: f, reason: collision with root package name */
    public final List f233943f;

    public f(List dataList, int i16, List list) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f233941d = dataList;
        this.f233942e = i16;
        this.f233943f = list;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f233941d;
        int size = list.size();
        int i16 = this.f233942e;
        return size > i16 ? i16 : list.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        i holder = (i) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        int iIntValue = ((Number) this.f233941d.get(i16)).intValue();
        ImageView imageView = holder.f233950d;
        imageView.setImageResource(iIntValue);
        mw4.k.a(imageView, "soontest" + i16, Integer.valueOf(i16));
        List list = this.f233943f;
        if (list != null) {
            Pair pairCreate = Pair.create(imageView, imageView.getTransitionName());
            kotlin.jvm.internal.o.f(pairCreate, "create(...)");
            list.add(pairCreate);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public i onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44041c7, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new i(viewInflate);
    }
}
