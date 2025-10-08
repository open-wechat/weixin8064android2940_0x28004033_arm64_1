package tr4;

import di5.l;
import java.io.File;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes5.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f366754d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        File it = (File) obj;
        o.g(it, "it");
        return Boolean.valueOf(it.isFile());
    }
}
