package ey0;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b extends c {

    /* renamed from: d, reason: collision with root package name */
    public final View f224504d;

    /* renamed from: e, reason: collision with root package name */
    public final String f224505e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String url, String path, View pagView, String str, boolean z16) {
        super(url, path, z16);
        o.g(url, "url");
        o.g(path, "path");
        o.g(pagView, "pagView");
        this.f224504d = pagView;
        this.f224505e = str;
    }
}
