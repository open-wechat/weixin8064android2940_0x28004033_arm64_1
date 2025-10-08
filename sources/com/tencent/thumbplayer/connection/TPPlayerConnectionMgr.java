package com.tencent.thumbplayer.connection;

import com.tencent.thumbplayer.api.connection.ITPPlayerConnection;
import com.tencent.thumbplayer.api.connection.TPPlayerConnectionNode;
import com.tencent.thumbplayer.core.connection.TPNativePlayerConnectionMgr;

/* loaded from: classes15.dex */
public class TPPlayerConnectionMgr implements ITPPlayerConnection {
    private TPNativePlayerConnectionMgr mNativeConnection = new TPNativePlayerConnectionMgr();

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public int activeAllConnections() {
        return this.mNativeConnection.activeAllConnections();
    }

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public int activeConnection(int i16) {
        return this.mNativeConnection.activeConnection(i16);
    }

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public int addConnection(long j16, TPPlayerConnectionNode tPPlayerConnectionNode, long j17, TPPlayerConnectionNode tPPlayerConnectionNode2) {
        return this.mNativeConnection.addConnection(j16, tPPlayerConnectionNode.getNativeNode(), j17, tPPlayerConnectionNode2.getNativeNode());
    }

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public void deactiveAllConnections() {
        this.mNativeConnection.deactiveAllConnections();
    }

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public void deactiveConnection(int i16) {
        this.mNativeConnection.deactiveConnection(i16);
    }

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public void init() {
        this.mNativeConnection.init();
    }

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public void removeConnection(int i16) {
        this.mNativeConnection.removeConnection(i16);
    }

    @Override // com.tencent.thumbplayer.api.connection.ITPPlayerConnection
    public void uninit() {
        this.mNativeConnection.unInit();
    }
}
