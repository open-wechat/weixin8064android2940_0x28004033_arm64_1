package com.tencent.mm.plugin.gallery.picker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.shadow.core.common.HostConstants;
import fj0.d;
import java.util.ArrayList;
import java.util.HashSet;
import jt2.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pt2.r0;
import uw4.e;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0006B\u001b\b\u0016\u0012\u0006\u00107\u001a\u000206\u0012\b\u00109\u001a\u0004\u0018\u000108\u00a2\u0006\u0004\b:\u0010;B#\b\u0016\u0012\u0006\u00107\u001a\u000206\u0012\b\u00109\u001a\u0004\u0018\u000108\u0012\u0006\u0010<\u001a\u00020\u0004\u00a2\u0006\u0004\b:\u0010=J\b\u0010\u0005\u001a\u00020\u0004H&R(\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR2\u0010&\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u001ej\b\u0012\u0004\u0012\u00028\u0000`\u001f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000'8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105\u00a8\u0006>"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/view/MediaItemView;", "Lcom/tencent/mm/plugin/gallery/model/GalleryItem$MediaItem;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/widget/FrameLayout;", "", "getLayoutId", "Lpt2/r0;", "d", "Lpt2/r0;", "getOnItemMediaSelectedListener", "()Lpt2/r0;", "setOnItemMediaSelectedListener", "(Lpt2/r0;)V", "onItemMediaSelectedListener", "Luw4/e;", "e", "Luw4/e;", "getHolder", "()Luw4/e;", "setHolder", "(Luw4/e;)V", "holder", "Ljava/util/HashSet;", "f", "Ljava/util/HashSet;", "getSelectedSet", "()Ljava/util/HashSet;", "setSelectedSet", "(Ljava/util/HashSet;)V", "selectedSet", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "g", "Ljava/util/ArrayList;", "getSelectedList", "()Ljava/util/ArrayList;", "setSelectedList", "(Ljava/util/ArrayList;)V", "selectedList", "Lfj0/d;", "h", "Lfj0/d;", "getLoader", "()Lfj0/d;", "setLoader", "(Lfj0/d;)V", HostConstants.LOADER_APPID, "Ljt2/a;", "adapter", "Ljt2/a;", "getAdapter", "()Ljt2/a;", "setAdapter", "(Ljt2/a;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class MediaItemView<T extends GalleryItem$MediaItem> extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public r0 onItemMediaSelectedListener;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public e holder;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public HashSet selectedSet;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public ArrayList selectedList;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public d loader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    public final a getAdapter() {
        o.o("adapter");
        throw null;
    }

    public final e getHolder() {
        e eVar = this.holder;
        if (eVar != null) {
            return eVar;
        }
        o.o("holder");
        throw null;
    }

    public abstract int getLayoutId();

    public final d getLoader() {
        d dVar = this.loader;
        if (dVar != null) {
            return dVar;
        }
        o.o(HostConstants.LOADER_APPID);
        throw null;
    }

    public final r0 getOnItemMediaSelectedListener() {
        return this.onItemMediaSelectedListener;
    }

    public final ArrayList<T> getSelectedList() {
        ArrayList<T> arrayList = this.selectedList;
        if (arrayList != null) {
            return arrayList;
        }
        o.o("selectedList");
        throw null;
    }

    public final HashSet<T> getSelectedSet() {
        HashSet<T> hashSet = this.selectedSet;
        if (hashSet != null) {
            return hashSet;
        }
        o.o("selectedSet");
        throw null;
    }

    public final void setAdapter(a aVar) {
        o.g(aVar, "<set-?>");
    }

    public final void setHolder(e eVar) {
        o.g(eVar, "<set-?>");
        this.holder = eVar;
    }

    public final void setLoader(d dVar) {
        o.g(dVar, "<set-?>");
        this.loader = dVar;
    }

    public final void setOnItemMediaSelectedListener(r0 r0Var) {
        this.onItemMediaSelectedListener = r0Var;
    }

    public final void setSelectedList(ArrayList<T> arrayList) {
        o.g(arrayList, "<set-?>");
        this.selectedList = arrayList;
    }

    public final void setSelectedSet(HashSet<T> hashSet) {
        o.g(hashSet, "<set-?>");
        this.selectedSet = hashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
