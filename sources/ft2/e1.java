package ft2;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e1 extends LinkedList {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f233389d = new byte[0];

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(Object obj) {
        boolean zAdd;
        synchronized (this.f233389d) {
            zAdd = super.add(obj);
        }
        return zAdd;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        synchronized (this.f233389d) {
            super.clear();
        }
    }

    public Object d() {
        synchronized (this.f233389d) {
            if (size() <= 0) {
                return null;
            }
            return poll();
        }
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public int size() {
        int size;
        synchronized (this.f233389d) {
            size = super.size();
        }
        return size;
    }
}
