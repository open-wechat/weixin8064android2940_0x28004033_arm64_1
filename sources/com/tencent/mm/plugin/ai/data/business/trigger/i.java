package com.tencent.mm.plugin.ai.data.business.trigger;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

@cv4.b
/* loaded from: classes9.dex */
public class i extends w {

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f70311d = new HashSet();

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.TriggerManager", "TriggerManager onAccountInitialized", null);
        Iterator it = this.f70311d.iterator();
        while (it.hasNext()) {
            ((h) it.next()).a();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.TriggerManager", "TriggerManager onAccountReleased", null);
        Iterator it = this.f70311d.iterator();
        while (it.hasNext()) {
            ((h) it.next()).b();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        m2.j("MicroMsg.TriggerManager", "TriggerManager oncreate", null);
        HashSet hashSet = this.f70311d;
        hashSet.add(new g());
        hashSet.add(new e());
    }
}
