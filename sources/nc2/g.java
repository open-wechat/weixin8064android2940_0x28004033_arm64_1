package nc2;

import java.util.LinkedList;
import kotlin.jvm.internal.i;
import wq4.ea1;
import wq4.kx1;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f309899a;

    /* renamed from: b, reason: collision with root package name */
    public final int f309900b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f309901c;

    /* renamed from: d, reason: collision with root package name */
    public final kx1 f309902d;

    /* renamed from: e, reason: collision with root package name */
    public final ea1 f309903e;

    /* renamed from: f, reason: collision with root package name */
    public final String f309904f;

    public g(int i16, int i17, LinkedList linkedList, kx1 kx1Var, ea1 ea1Var, String str, int i18, i iVar) {
        linkedList = (i18 & 4) != 0 ? null : linkedList;
        kx1Var = (i18 & 8) != 0 ? null : kx1Var;
        ea1Var = (i18 & 16) != 0 ? null : ea1Var;
        str = (i18 & 32) != 0 ? "" : str;
        this.f309899a = i16;
        this.f309900b = i17;
        this.f309901c = linkedList;
        this.f309902d = kx1Var;
        this.f309903e = ea1Var;
        this.f309904f = str;
    }
}
