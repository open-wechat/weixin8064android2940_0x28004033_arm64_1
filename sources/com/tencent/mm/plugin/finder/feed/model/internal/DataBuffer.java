package com.tencent.mm.plugin.finder.feed.model.internal;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000 \u001d*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u001eB\u0019\b\u0016\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aB!\b\u0016\u0012\u0006\u0010\u001b\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001cJ\u0018\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0096\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\b\u001a\u00020\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tJ\u0016\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/ArrayList;", "", oa.b.INDEX, "get", "(I)Ljava/lang/Object;", "Loh5/f0;", "clearBuffer", "", "getBuffer", "", "elements", "", "setBuffer", "element", "contains", "(Ljava/lang/Object;)Z", "buffer", "Ljava/util/List;", "getTotalSize", "()I", "totalSize", "getOffset", "offset", "<init>", "(Ljava/util/ArrayList;)V", "t", "(Ljava/lang/Object;Ljava/util/ArrayList;)V", "Companion", "com/tencent/mm/plugin/finder/feed/model/internal/t", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class DataBuffer<T> extends ArrayList<T> {
    public static final t Companion = new t(null);
    public static final String TAG = "DataBuffer";
    private final List<T> buffer;

    public DataBuffer(ArrayList<T> buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.buffer = buffer;
    }

    public final void clearBuffer() {
        this.buffer.clear();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return super.contains(element) || this.buffer.contains(element);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T get(int i16) {
        return i16 < size() ? (T) super.get(i16) : this.buffer.get((i16 - size()) + getOffset());
    }

    public final List<T> getBuffer() {
        return this.buffer;
    }

    public final int getOffset() {
        Object objI0 = ph5.n0.i0(this);
        if (objI0 != null) {
            return this.buffer.indexOf(objI0) + 1;
        }
        return 0;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final int getTotalSize() {
        return size() + (this.buffer.size() - getOffset());
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i16) {
        return (T) removeAt(i16);
    }

    public /* bridge */ Object removeAt(int i16) {
        return super.remove(i16);
    }

    public final boolean setBuffer(Collection<? extends T> elements) {
        clearBuffer();
        if (elements == null) {
            return false;
        }
        m2.j(TAG, "[addAllBuffer] " + elements.size(), null);
        return this.buffer.addAll(elements);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* synthetic */ DataBuffer(ArrayList arrayList, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? new ArrayList() : arrayList);
    }

    public DataBuffer(T t16, ArrayList<T> buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.buffer = buffer;
        add(t16);
    }

    public /* synthetic */ DataBuffer(Object obj, ArrayList arrayList, int i16, kotlin.jvm.internal.i iVar) {
        this(obj, (i16 & 2) != 0 ? new ArrayList() : arrayList);
    }
}
