package i64;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f267390d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f267391e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f267392f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f267393g;

    /* renamed from: h, reason: collision with root package name */
    public p f267394h;

    public e(ArrayList itemList) {
        o.g(itemList, "itemList");
        this.f267390d = itemList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f267390d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16 == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        o.g(holder, "holder");
        m2.j("MicroMsg.TopicSelfStatusAdapter", "onBindViewHolder " + i16, null);
        if (holder instanceof c) {
            Object obj = this.f267390d.get(i16);
            o.f(obj, "get(...)");
            a aVar = (a) obj;
            c cVar = (c) holder;
            cVar.f267385e.setText(aVar.f267376a);
            cVar.f267386f.b(aVar.f267378c, aVar.f267379d);
        }
        holder.itemView.setOnClickListener(new d(i16, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        m2.j("MicroMsg.TopicSelfStatusAdapter", "onCreateViewHolder >> " + i16, null);
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dhd, (ViewGroup) null);
            o.f(viewInflate, "inflate(...)");
            return new b(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dhe, (ViewGroup) null);
        o.f(viewInflate2, "inflate(...)");
        return new c(viewInflate2);
    }
}
