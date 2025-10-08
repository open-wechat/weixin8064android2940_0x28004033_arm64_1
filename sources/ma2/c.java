package ma2;

import android.content.Context;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import na2.h;

/* loaded from: classes3.dex */
public final class c extends b75.c {

    /* renamed from: b */
    public final Context f303693b;

    /* renamed from: c */
    public final n92.c f303694c;

    /* renamed from: d */
    public final LivePreviewView f303695d;

    /* renamed from: e */
    public int f303696e;

    /* renamed from: f */
    public final HashMap f303697f;

    /* renamed from: g */
    public final LinkedList f303698g;

    /* renamed from: h */
    public boolean f303699h;

    /* renamed from: i */
    public int f303700i;

    public c(Context context, n92.c pluginAbility, LivePreviewView previewView) {
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(previewView, "previewView");
        this.f303693b = context;
        this.f303694c = pluginAbility;
        this.f303695d = previewView;
        this.f303696e = 1;
        this.f303697f = new HashMap();
        this.f303698g = new LinkedList();
    }

    @Override // b75.c
    public int a() {
        return this.f303698g.size();
    }

    @Override // b75.c
    public Object b(int i16) {
        Object obj = this.f303698g.get(i16);
        o.f(obj, "get(...)");
        return (l92.a) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0072  */
    @Override // b75.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View c(int r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ma2.c.c(int, java.lang.Object):android.view.View");
    }

    @Override // b75.c
    public b75.b e(int i16) {
        return ((l92.a) this.f303698g.get(i16)).f296807b;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0111  */
    @Override // b75.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(int r27, android.view.View r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ma2.c.g(int, android.view.View):void");
    }

    public final void h(int i16, LinkedList data) {
        o.g(data, "data");
        this.f303696e = i16;
        this.f303700i = this.f303700i;
        m2.j("MicDecorLayoutAdapter", "updateData rightOffestSize: " + this.f303700i + " data: " + data, null);
        LinkedList linkedList = this.f303698g;
        linkedList.clear();
        linkedList.addAll(data);
        int size = linkedList.size();
        HashMap map = this.f303697f;
        if (size == 0) {
            m2.j("MicDecorLayoutAdapter", "updateData clear cache", null);
            map.clear();
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((h) ((Map.Entry) it.next()).getValue()).setCorner(0);
        }
        f();
    }
}
