package uy3;

import com.tencent.mm.plugin.sns.ui.SnsMsgUI;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public class h implements a {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f376921a;

    /* renamed from: b, reason: collision with root package name */
    public final String f376922b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f376923c;

    public h(SnsMsgUI ui6) {
        o.g(ui6, "ui");
        this.f376922b = "MicroMsg.SnsMsgStopRemindPreCheckCallback";
        this.f376921a = new WeakReference(ui6);
    }
}
