package com.tencent.mm.plugin.finder.feed.model.internal;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0010\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\b\f\u0010\u000bJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0006\u0010\u0010\u001a\u00020\u000fJ \u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012J#\u0010\u0016\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\u00a2\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u000f8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/internal/DataStore;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "isEmpty", "", "getSize", "getLast", "()Ljava/lang/Object;", oa.b.INDEX, "get", "(I)Ljava/lang/Object;", "safeGet", "Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;", "getDataListJustForAdapter", "", "getListInfo", ExifInterface.LONGITUDE_EAST, "Ljava/lang/Class;", "clazz", "", "getListOfType", "getLastItemOfType", "(Ljava/lang/Class;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "dataList", "Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;", "getDataList", "()Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;", "setDataList", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/DataBuffer;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class DataStore<T> {
    private String TAG = "Finder." + getClass().getSimpleName() + "_@" + hashCode();
    private DataBuffer<T> dataList = new DataBuffer<>(new ArrayList());

    public final T get(int i16) {
        return this.dataList.get(i16);
    }

    public final DataBuffer<T> getDataList() {
        return this.dataList;
    }

    public final DataBuffer<T> getDataListJustForAdapter() {
        return this.dataList;
    }

    public final T getLast() {
        return (T) ph5.n0.i0(this.dataList);
    }

    public final <E> E getLastItemOfType(Class<E> clazz) {
        T tPrevious;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        DataBuffer<T> dataBuffer = this.dataList;
        ListIterator<T> listIterator = dataBuffer.listIterator(dataBuffer.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                tPrevious = null;
                break;
            }
            tPrevious = listIterator.previous();
            if (clazz.isInstance(tPrevious)) {
                break;
            }
        }
        if (tPrevious != null) {
            return (E) tPrevious;
        }
        return null;
    }

    public final String getListInfo() {
        String str = "DataStore: info count: " + this.dataList.size();
        m2.j(getTAG(), str, null);
        int i16 = 0;
        for (T t16 : this.dataList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            m2.j(getTAG(), "DataStore:index " + i16 + " obj:" + t16, null);
            i16 = i17;
        }
        return str;
    }

    public final <E> List<E> getListOfType(Class<E> clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        ArrayList arrayList = new ArrayList();
        for (T t16 : this.dataList) {
            if (clazz.isInstance(t16)) {
                arrayList.add(t16);
            }
        }
        return arrayList;
    }

    public final int getSize() {
        return this.dataList.size();
    }

    public String getTAG() {
        return this.TAG;
    }

    public final boolean isEmpty() {
        return this.dataList.isEmpty();
    }

    public final T safeGet(int i16) {
        if (i16 < 0 || i16 >= this.dataList.size()) {
            return null;
        }
        return this.dataList.get(i16);
    }

    public final void setDataList(DataBuffer<T> dataBuffer) {
        kotlin.jvm.internal.o.g(dataBuffer, "<set-?>");
        this.dataList = dataBuffer;
    }

    public void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.TAG = str;
    }
}
