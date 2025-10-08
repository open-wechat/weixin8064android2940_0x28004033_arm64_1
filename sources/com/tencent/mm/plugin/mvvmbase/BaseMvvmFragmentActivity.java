package com.tencent.mm.plugin.mvvmbase;

import com.tencent.mm.ui.vas.launcher.VASLauncher;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mb3.b;
import mw4.j;
import r35.e;
import r75.h1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmFragmentActivity;", "Lcom/tencent/mm/ui/vas/launcher/VASLauncher;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class BaseMvvmFragmentActivity extends VASLauncher {

    /* renamed from: h, reason: collision with root package name */
    public final boolean f143230h = true;

    /* renamed from: S6, reason: from getter */
    public boolean getF143230h() {
        return this.f143230h;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(b.class);
        if (getF143230h()) {
            set.add(h1.class);
        }
        set.add(j.class);
        set.add(e.class);
    }
}
