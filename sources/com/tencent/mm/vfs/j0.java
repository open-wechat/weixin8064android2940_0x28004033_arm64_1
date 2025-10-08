package com.tencent.mm.vfs;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f199694a = {"EnMicroMsg.db", "EnMicroMsg.db-shm", "EnMicroMsg.db-wal"};

    /* renamed from: b, reason: collision with root package name */
    public static final Map f199695b = ph5.c1.j(new oh5.l(0, "read"), new oh5.l(1, "write"), new oh5.l(3, "delete"), new oh5.l(5, "mkdir"), new oh5.l(7, "copy"), new oh5.l(8, "move"), new oh5.l(9, "moveOut"));

    /* renamed from: c, reason: collision with root package name */
    public static final Map f199696c = ph5.c1.j(new oh5.l(0, "ok"), new oh5.l(1, StateEvent.ProcessResult.FAILED), new oh5.l(2, "denied"));
}
