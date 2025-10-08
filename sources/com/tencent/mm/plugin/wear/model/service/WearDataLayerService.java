package com.tencent.mm.plugin.wear.model.service;

import android.os.Bundle;
import ch4.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.Wearable;
import com.google.android.gms.wearable.WearableListenerService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;
import kv1.c;
import rj.k;
import vj0.b;

/* loaded from: classes11.dex */
public class WearDataLayerService extends WearableListenerService {
    public final Bundle a(byte[] bArr) throws IOException {
        Bundle bundle = new Bundle();
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        int i16 = dataInputStream.readInt();
        bundle.putInt("key_connecttype", i16);
        int i17 = dataInputStream.readInt();
        bundle.putInt("key_sessionid", i17);
        int i18 = dataInputStream.readInt();
        bundle.putInt("key_funid", i18);
        int i19 = dataInputStream.readInt();
        if (i19 > 0 && i19 < bArr.length) {
            byte[] bArr2 = new byte[i19];
            dataInputStream.readFully(bArr2);
            bundle.putByteArray("key_data", bArr2);
        } else if (i19 >= bArr.length) {
            throw new IOException("contentLength too large " + i19);
        }
        m2.j("MicroMsg.Wear.WearDataLayerService", "receive data connectType=%d sessionId=%d funId=%d contentLength=%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        return bundle;
    }

    public r6 b(String str) throws NoSuchAlgorithmException {
        String strG = k.g(str.getBytes());
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = b.i0("Wear");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        boolean z16 = x8.f182599a;
        if (strG == null) {
            strG = "wear_file";
        }
        r6 r6Var = new r6(r6VarI0, strG);
        if (r6Var.m()) {
            r6Var.l();
        }
        return r6Var;
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onChannelClosed(Channel channel, int i16, int i17) {
        m2.j("MicroMsg.Wear.WearDataLayerService", "onChannelClosed %s %s %d %d", channel.getPath(), channel.getNodeId(), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onChannelOpened(Channel channel) throws NoSuchAlgorithmException {
        String path = channel.getPath();
        String nodeId = channel.getNodeId();
        r6 r6VarB = b(path);
        m2.j("MicroMsg.Wear.WearDataLayerService", "onChannelOpened %s %s %s", path, nodeId, r6VarB.o());
        try {
            r6VarB.k();
        } catch (IOException e16) {
            m2.n("MicroMsg.Wear.WearDataLayerService", e16, "onChannelOpened", new Object[0]);
        }
        try {
            GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(a3.f181960a).addApi(Wearable.API).build();
            if (!googleApiClientBuild.isConnected()) {
                m2.j("MicroMsg.Wear.GlobalConnection", "connect to google api client", null);
                ConnectionResult connectionResultBlockingConnect = googleApiClientBuild.blockingConnect(30L, TimeUnit.SECONDS);
                if (!connectionResultBlockingConnect.isSuccess()) {
                    m2.e("MicroMsg.Wear.GlobalConnection", "google api client connect error, code=%d, ", Integer.valueOf(connectionResultBlockingConnect.getErrorCode()));
                }
            }
            channel.receiveFile(googleApiClientBuild, r6VarB.f199852d.h(), false);
        } catch (Exception e17) {
            m2.n("MicroMsg.Wear.WearDataLayerService", e17, null, new Object[0]);
        }
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.Wear.WearDataLayerService", "onCreate", null);
        c.c(kv1.b.WEAR_SERVICE_CREATE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0119  */
    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.DataApi.DataListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDataChanged(com.google.android.gms.wearable.DataEventBuffer r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wear.model.service.WearDataLayerService.onDataChanged(com.google.android.gms.wearable.DataEventBuffer):void");
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.Wear.WearDataLayerService", "onDestroy", null);
        super.onDestroy();
        c.c(kv1.b.WEAR_SERVICE_DESTROY);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onInputClosed(Channel channel, int i16, int i17) throws NoSuchAlgorithmException {
        int iIntValue;
        String path = channel.getPath();
        m2.j("MicroMsg.Wear.WearDataLayerService", "onInputClosed %s %s %d %d", path, channel.getNodeId(), Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 0) {
            r6 r6VarB = b(path);
            m2.j("MicroMsg.Wear.WearDataLayerService", "onInputClosed %s, %d", r6VarB.o(), Long.valueOf(r6VarB.z()));
            Bundle bundle = new Bundle();
            bundle.putInt("key_connecttype", 1);
            try {
                iIntValue = Integer.valueOf(path.split("/")[4]).intValue();
            } catch (Exception unused) {
                iIntValue = 0;
            }
            bundle.putInt("key_funid", iIntValue);
            bundle.putInt("key_sessionid", 0);
            bundle.putByteArray("key_data", r6VarB.o().getBytes());
            a.a(bundle);
        }
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.MessageApi.MessageListener
    public void onMessageReceived(MessageEvent messageEvent) {
        boolean zEquals;
        m2.j("MicroMsg.Wear.WearDataLayerService", "onMessageReceived %s", messageEvent.getPath());
        try {
            zEquals = messageEvent.getPath().split("/")[2].equals(PutDataRequest.WEAR_URI_SCHEME);
        } catch (Exception unused) {
            zEquals = false;
        }
        if (zEquals) {
            try {
                byte[] data = messageEvent.getData();
                m2.j("MicroMsg.Wear.WearDataLayerService", "receive data = %d", Integer.valueOf(data.length));
                a.a(a(data));
            } catch (IOException e16) {
                m2.n("MicroMsg.Wear.WearDataLayerService", e16, "decode message error", new Object[0]);
            }
        }
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onOutputClosed(Channel channel, int i16, int i17) {
        m2.j("MicroMsg.Wear.WearDataLayerService", "onOutputClosed %s %s %d %d", channel.getPath(), channel.getNodeId(), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.google.android.gms.wearable.WearableListenerService
    public void onPeerConnected(Node node) {
        m2.j("MicroMsg.Wear.WearDataLayerService", "onPeerConnected %s", node.getId());
        Bundle bundle = new Bundle();
        bundle.putInt("key_connecttype", 3);
        bundle.putInt("key_funid", 1);
        bundle.putByteArray("key_data", node.getId().getBytes());
        a.a(bundle);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService
    public void onPeerDisconnected(Node node) {
        m2.j("MicroMsg.Wear.WearDataLayerService", "onPeerDisconnected %s", node.getId());
        Bundle bundle = new Bundle();
        bundle.putInt("key_connecttype", 3);
        bundle.putInt("key_funid", -1);
        bundle.putByteArray("key_data", node.getId().getBytes());
        a.a(bundle);
    }
}
