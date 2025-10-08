package com.tencent.mm.storage;

/* loaded from: classes13.dex */
public abstract class da extends ht4.q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f183331d = {"CREATE TABLE IF NOT EXISTS verifycontact ( id INTEGER PRIMARY KEY, username varchar(40), nickname varchar(40), fullpy varchar(60), shortpy varchar(40), imgflag int, scene int, content text, status int, reserved1 int,reserved2 int,reserved3 text,reserved4 text)", "CREATE UNIQUE INDEX IF NOT EXISTS verifyContactIndex  ON verifycontact ( username )"};
}
