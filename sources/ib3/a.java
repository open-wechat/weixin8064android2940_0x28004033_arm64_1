package ib3;

import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;
import l65.k;
import zk5.q;
import zk5.t;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a */
    public volatile k f269184a;

    /* renamed from: b */
    public final Set f269185b;

    /* renamed from: c */
    public final Set f269186c;

    /* renamed from: d */
    public final Set f269187d;

    /* renamed from: e */
    public final t f269188e;

    /* renamed from: f */
    public q2 f269189f;

    public a(k kVar, Set pending, Set requesting, Set readyTimes, t channel, q2 q2Var, int i16, kotlin.jvm.internal.i iVar) {
        kVar = (i16 & 1) != 0 ? null : kVar;
        pending = (i16 & 2) != 0 ? new HashSet() : pending;
        requesting = (i16 & 4) != 0 ? new HashSet() : requesting;
        readyTimes = (i16 & 8) != 0 ? new HashSet() : readyTimes;
        channel = (i16 & 16) != 0 ? new q(10) : channel;
        q2Var = (i16 & 32) != 0 ? null : q2Var;
        o.g(pending, "pending");
        o.g(requesting, "requesting");
        o.g(readyTimes, "readyTimes");
        o.g(channel, "channel");
        this.f269184a = kVar;
        this.f269185b = pending;
        this.f269186c = requesting;
        this.f269187d = readyTimes;
        this.f269188e = channel;
        this.f269189f = q2Var;
    }
}
