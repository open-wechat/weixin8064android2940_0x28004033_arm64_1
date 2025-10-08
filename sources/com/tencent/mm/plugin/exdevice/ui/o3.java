package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.widget.BaseAdapter;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class o3 extends BaseAdapter {

    /* renamed from: d */
    public final Context f94057d;

    /* renamed from: e */
    public final String f94058e;

    /* renamed from: f */
    public final boolean f94059f;

    /* renamed from: g */
    public final LinkedList f94060g;

    public o3(Context context, String str) {
        this.f94057d = context;
        this.f94058e = str;
        this.f94059f = nt0.w1.s().equals(str);
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f94060g = ((dw1.s) zVar.a((AppCompatActivity) context).a(dw1.s.class)).f216832g;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f94060g;
        if (x8.L0(linkedList)) {
            return 2;
        }
        return linkedList.size() + 2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return Integer.valueOf(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (i16 == 0) {
            return 0;
        }
        if (i16 > 0) {
            LinkedList linkedList = this.f94060g;
            if (!x8.L0(linkedList) && i16 <= linkedList.size()) {
                return 1;
            }
        }
        return this.f94059f ? 2 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:446:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:802:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.Collection, java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r0v45, types: [kq1.a] */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r30, android.view.View r31, android.view.ViewGroup r32) {
        /*
            Method dump skipped, instructions count: 2322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.ui.o3.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 4;
    }
}
