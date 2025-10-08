package com.tencent.mm.plugin.mvvmbase;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASActivity;
import d05.z;
import di5.l;
import ft4.a;
import ft4.c;
import ft4.f;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mb3.b;
import mw4.j;
import ob3.n;
import r75.h1;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0005*\u00020\u0004J\u001e\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bJ$\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\fJ\u001e\u0010\u000f\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ$\u0010\u000f\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\f\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "Lcom/tencent/mm/ui/vas/VASActivity;", "Lcom/tencent/mm/sdk/coroutines/LifecycleScope;", "getUICScope", "Lft4/a;", "State", "Lft4/f;", "getStateCenter", "Lft4/c;", "processor", "Loh5/f0;", "process", "Lkotlin/Function1;", "Lat4/a;", "observer", "observe", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class BaseMvvmActivity extends VASActivity {
    public final <State extends a> f getStateCenter() {
        for (UIComponent uIComponent : getUiComponents()) {
            if (uIComponent instanceof n) {
                f fVar = ((n) uIComponent).f317682d;
                if (fVar instanceof f) {
                    return fVar;
                }
                return null;
            }
        }
        return null;
    }

    public final LifecycleScope getUICScope() {
        return ((b) z.f207384a.a(this).a(b.class)).B3();
    }

    public final <State extends a> void observe(at4.a observer) {
        o.g(observer, "observer");
        f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.o0(this, observer);
        }
    }

    public final <State extends a> void process(c processor) {
        o.g(processor, "processor");
        f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.W(this, processor);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(b.class);
        set.add(h1.class);
        set.add(j.class);
    }

    public final <State extends a> void observe(l observer) {
        o.g(observer, "observer");
        f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.r(this, observer);
        }
    }

    public final <State extends a> void process(l processor) {
        o.g(processor, "processor");
        f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.l3(this, processor);
        }
    }
}
