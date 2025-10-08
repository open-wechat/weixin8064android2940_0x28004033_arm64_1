package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f74000a = new HashMap();

    public static void a(String str, int i16) {
        MMToClientEvent mMToClientEvent;
        m2.j("MicroMsg.MMToClientEventCenter", "notify unread:%d", Integer.valueOf(i16));
        HashMap map = f74000a;
        synchronized (map) {
            mMToClientEvent = (MMToClientEvent) map.get(str);
        }
        if (mMToClientEvent == null) {
            m2.e("MicroMsg.MMToClientEventCenter", "notify fail!!! The MMToClientEvent isn't exist!!!", null);
            return;
        }
        synchronized (mMToClientEvent) {
            mMToClientEvent.f73967f = 4;
            mMToClientEvent.f73972n = i16;
            mMToClientEvent.c();
        }
    }

    public static void b(String str, Parcelable parcelable) {
        MMToClientEvent mMToClientEvent;
        HashMap map = f74000a;
        synchronized (map) {
            mMToClientEvent = (MMToClientEvent) map.get(str);
        }
        if (mMToClientEvent == null) {
            m2.e("MicroMsg.MMToClientEventCenter", "notify failed, appId[%s] data[%s]", str, parcelable);
            return;
        }
        if (mMToClientEvent == null || parcelable == null) {
            return;
        }
        if (parcelable == null) {
            mMToClientEvent.getClass();
            return;
        }
        synchronized (mMToClientEvent) {
            mMToClientEvent.f73967f = 5;
            mMToClientEvent.f73973o = parcelable.getClass().getName();
            mMToClientEvent.f73974p = parcelable;
            mMToClientEvent.c();
        }
    }
}
