package ai5;

import java.io.File;
import java.util.ArrayDeque;

/* loaded from: classes14.dex */
public final class j extends ph5.c {

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f3716f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f3717g;

    public j(l lVar) {
        this.f3717g = lVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f3716f = arrayDeque;
        if (lVar.f3719a.isDirectory()) {
            arrayDeque.push(c(lVar.f3719a));
        } else if (lVar.f3719a.isFile()) {
            arrayDeque.push(new h(this, lVar.f3719a));
        } else {
            this.f327393d = 2;
        }
    }

    @Override // ph5.c
    public void b() {
        File file;
        File fileA;
        while (true) {
            ArrayDeque arrayDeque = this.f3716f;
            k kVar = (k) arrayDeque.peek();
            if (kVar == null) {
                file = null;
                break;
            }
            fileA = kVar.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else if (kotlin.jvm.internal.o.b(fileA, kVar.f3718a) || !fileA.isDirectory() || arrayDeque.size() >= this.f3717g.f3721c) {
                break;
            } else {
                arrayDeque.push(c(fileA));
            }
        }
        file = fileA;
        if (file == null) {
            this.f327393d = 2;
        } else {
            this.f327394e = file;
            this.f327393d = 1;
        }
    }

    public final f c(File file) {
        int iOrdinal = this.f3717g.f3720b.ordinal();
        if (iOrdinal == 0) {
            return new i(this, file);
        }
        if (iOrdinal == 1) {
            return new g(this, file);
        }
        throw new oh5.j();
    }
}
