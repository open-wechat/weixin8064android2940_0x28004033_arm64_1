package com.tencent.mm.sticker.ui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ou4.e;
import ou4.f;
import ou4.j;
import r75.a0;
import tu4.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\r\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/sticker/ui/view/CaptureStickerHint;", "Landroid/widget/LinearLayout;", "", "Lou4/j;", "stickerPack", "Loh5/f0;", "setStickerPack", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sticker_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CaptureStickerHint extends LinearLayout implements a0 {

    /* renamed from: m, reason: collision with root package name */
    public static final SparseArray f183212m;

    /* renamed from: n, reason: collision with root package name */
    public static final SparseArray f183213n;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f183214d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f183215e;

    /* renamed from: f, reason: collision with root package name */
    public j f183216f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f183217g;

    /* renamed from: h, reason: collision with root package name */
    public int f183218h;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f183219i;

    static {
        SparseArray sparseArray = new SparseArray();
        f183212m = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        f183213n = sparseArray2;
        sparseArray.put(10, new int[]{R.drawable.bs8, R.drawable.bs9});
        sparseArray.put(11, new int[]{R.drawable.bs6, R.drawable.bs7});
        sparseArray.put(12, new int[]{R.drawable.f38885bs4, R.drawable.bs5});
        sparseArray.put(13, new int[]{R.drawable.bs_, R.drawable.bsa});
        sparseArray.put(14, new int[]{R.drawable.brw, R.drawable.brx});
        sparseArray.put(15, new int[]{R.drawable.bry, R.drawable.brz});
        sparseArray.put(16, new int[]{R.drawable.f38883bs2, R.drawable.f38884bs3});
        sparseArray.put(17, new int[]{R.drawable.f38881bs0, R.drawable.f38882bs1});
        sparseArray.put(100, new int[]{R.drawable.bsh, R.drawable.bsi});
        sparseArray.put(101, new int[]{R.drawable.bsr, R.drawable.bss});
        sparseArray.put(102, new int[]{R.drawable.bsv, R.drawable.bsw});
        sparseArray.put(103, new int[]{R.drawable.bsd, R.drawable.bse});
        sparseArray.put(104, new int[]{R.drawable.bsp, R.drawable.bsq});
        sparseArray.put(105, new int[]{R.drawable.bsl, R.drawable.bsm});
        sparseArray.put(106, new int[]{R.drawable.bsj, R.drawable.bsk});
        sparseArray.put(107, new int[]{R.drawable.bsn, R.drawable.bso});
        sparseArray.put(108, new int[]{R.drawable.bst, R.drawable.bsu});
        sparseArray.put(109, new int[]{R.drawable.bsx, R.drawable.bsy});
        sparseArray.put(110, new int[]{R.drawable.bsb, R.drawable.bsc});
        sparseArray.put(112, new int[]{R.drawable.bsf, R.drawable.bsg});
        sparseArray2.put(10, new int[]{R.string.jkl, R.string.jkm});
        sparseArray2.put(11, new int[]{R.string.jkj, R.string.jkk});
        sparseArray2.put(12, new int[]{R.string.jkh, R.string.jki});
        sparseArray2.put(13, new int[]{R.string.jkn, R.string.jko});
        sparseArray2.put(14, new int[]{R.string.jk_, R.string.jka});
        sparseArray2.put(15, new int[]{R.string.jkb, R.string.jkc});
        sparseArray2.put(16, new int[]{R.string.jkf, R.string.jkg});
        sparseArray2.put(17, new int[]{R.string.jkd, R.string.jke});
        sparseArray2.put(100, new int[]{R.string.jkv, R.string.jkw});
        sparseArray2.put(101, new int[]{R.string.f49052jl5, R.string.jl6});
        sparseArray2.put(102, new int[]{R.string.jl9, R.string.jl_});
        sparseArray2.put(103, new int[]{R.string.jkr, R.string.jks});
        sparseArray2.put(104, new int[]{R.string.f49050jl3, R.string.f49051jl4});
        sparseArray2.put(105, new int[]{R.string.jkz, R.string.f49047jl0});
        sparseArray2.put(106, new int[]{R.string.jkx, R.string.jky});
        sparseArray2.put(107, new int[]{R.string.f49048jl1, R.string.f49049jl2});
        sparseArray2.put(108, new int[]{R.string.jl7, R.string.jl8});
        sparseArray2.put(109, new int[]{R.string.jla, R.string.jlb});
        sparseArray2.put(110, new int[]{R.string.jkp, R.string.jkq});
        sparseArray2.put(112, new int[]{R.string.jkt, R.string.jku});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptureStickerHint(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f183217g = new LinkedList();
        this.f183219i = new a(this);
        View.inflate(context, R.layout.cvw, this);
        View viewFindViewById = findViewById(R.id.f43320nj2);
        o.f(viewFindViewById, "findViewById(...)");
        this.f183214d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f43321nj3);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f183215e = (TextView) viewFindViewById2;
    }

    public final void a() {
        int i16 = this.f183218h;
        LinkedList linkedList = this.f183217g;
        int size = linkedList.size();
        ImageView imageView = this.f183214d;
        if (i16 >= size) {
            imageView.setImageDrawable(null);
            setVisibility(8);
            return;
        }
        setVisibility(0);
        SparseArray sparseArray = f183213n;
        Object obj = linkedList.get(this.f183218h);
        o.f(obj, "get(...)");
        int[] iArr = (int[]) sparseArray.get(((Number) obj).intValue());
        TextView textView = this.f183215e;
        if (iArr == null) {
            textView.setText((CharSequence) null);
        } else if (this.f183218h == 0) {
            textView.setText(iArr[0]);
        } else {
            textView.setText(iArr[1]);
        }
        SparseArray sparseArray2 = f183212m;
        Object obj2 = linkedList.get(this.f183218h);
        o.f(obj2, "get(...)");
        int[] iArr2 = (int[]) sparseArray2.get(((Number) obj2).intValue());
        if (iArr2 != null) {
            s05.a aVar = new s05.a();
            for (int i17 : iArr2) {
                Drawable drawable = getContext().getDrawable(i17);
                o.d(drawable);
                aVar.addFrame(drawable, 300);
            }
            imageView.setImageDrawable(aVar);
            aVar.start();
        } else {
            imageView.setImageDrawable(null);
        }
        this.f183218h++;
        postDelayed(this.f183219i, 2000L);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setOrientation(1);
        setGravity(17);
    }

    public final void setStickerPack(j jVar) {
        HashMap map;
        Collection collectionValues;
        HashMap map2;
        Collection collectionValues2;
        HashMap map3;
        Collection collectionValues3;
        if (o.b(this.f183216f, jVar)) {
            return;
        }
        removeCallbacks(this.f183219i);
        this.f183216f = jVar;
        LinkedList linkedList = this.f183217g;
        linkedList.clear();
        if (jVar != null) {
            LinkedList linkedList2 = new LinkedList();
            f fVar = jVar.f322575h;
            if (fVar != null && (map3 = fVar.f322564f) != null && (collectionValues3 = map3.values()) != null) {
                linkedList2.addAll(collectionValues3);
            }
            f fVar2 = jVar.f322576i;
            if (fVar2 != null && (map2 = fVar2.f322564f) != null && (collectionValues2 = map2.values()) != null) {
                linkedList2.addAll(collectionValues2);
            }
            f fVar3 = jVar.f322577j;
            if (fVar3 != null && (map = fVar3.f322564f) != null && (collectionValues = map.values()) != null) {
                linkedList2.addAll(collectionValues);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                int i16 = ((e) it.next()).f322554b;
                Integer numValueOf = i16 > 0 ? Integer.valueOf(i16) : null;
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
            }
            linkedList.addAll(arrayList);
        }
        if (linkedList.size() > 0) {
            this.f183218h = 0;
            a();
        } else {
            this.f183214d.setImageDrawable(null);
            setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptureStickerHint(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
