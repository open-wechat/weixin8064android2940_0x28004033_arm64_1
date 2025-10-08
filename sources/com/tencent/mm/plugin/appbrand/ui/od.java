package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ui.launcher.LauncherUIRegistry$LauncherUIMoveTaskToBackEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum od implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f84679d = null;

    od() {
    }

    @Override // zq.q
    public Object get() {
        Object mdVar = this.f84679d;
        if (mdVar == null) {
            synchronized (this) {
                mdVar = this.f84679d;
                if (mdVar == null) {
                    mdVar = new md();
                    this.f84679d = mdVar;
                }
            }
        }
        return (md) mdVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return nd.f84661a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, LauncherUIRegistry$LauncherUIMoveTaskToBackEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(md.class.getName());
    }
}
