package qo3;

import android.content.ComponentName;
import android.content.Intent;
import java.util.List;
import ph5.n0;

/* loaded from: classes4.dex */
public class c implements o {

    /* renamed from: a, reason: collision with root package name */
    public final List f338431a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f338432b;

    /* renamed from: c, reason: collision with root package name */
    public final int f338433c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f338434d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f338435e;

    public c(List activityNameList, Class clazz, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(activityNameList, "activityNameList");
        kotlin.jvm.internal.o.g(clazz, "clazz");
        this.f338431a = activityNameList;
        this.f338432b = clazz;
        this.f338433c = i16;
        this.f338434d = z16;
        this.f338435e = oh5.h.a(new b(this));
    }

    @Override // qo3.o
    public boolean a() {
        return this.f338434d;
    }

    @Override // qo3.o
    public boolean b(Intent intent) {
        String str;
        String className;
        if (intent == null) {
            return false;
        }
        ComponentName component = intent.getComponent();
        if (component == null || (className = component.getClassName()) == null || (str = (String) n0.i0(wk5.n0.b0(className, new String[]{"."}, false, 0, 6, null))) == null) {
            str = "";
        }
        return this.f338431a.contains(str);
    }

    @Override // qo3.o
    public com.tencent.mm.protobuf.f c() {
        com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) ((oh5.n) this.f338435e).getValue();
        kotlin.jvm.internal.o.f(fVar, "<get-data>(...)");
        return fVar;
    }

    @Override // qo3.o
    public int getType() {
        return this.f338433c;
    }
}
