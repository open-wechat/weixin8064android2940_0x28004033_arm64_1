package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* loaded from: classes11.dex */
final class zzkc extends SSLSocket {
    private final SSLSocket zzarj;

    public zzkc(zzkb zzkbVar, SSLSocket sSLSocket) {
        this.zzarj = sSLSocket;
    }

    @Override // javax.net.ssl.SSLSocket
    public final void addHandshakeCompletedListener(HandshakeCompletedListener handshakeCompletedListener) {
        this.zzarj.addHandshakeCompletedListener(handshakeCompletedListener);
    }

    @Override // java.net.Socket
    public final void bind(SocketAddress socketAddress) throws IOException {
        this.zzarj.bind(socketAddress);
    }

    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.zzarj.close();
    }

    @Override // java.net.Socket
    public final void connect(SocketAddress socketAddress) throws IOException {
        this.zzarj.connect(socketAddress);
    }

    public final boolean equals(Object obj) {
        return this.zzarj.equals(obj);
    }

    @Override // java.net.Socket
    public final SocketChannel getChannel() {
        return this.zzarj.getChannel();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getEnableSessionCreation() {
        return this.zzarj.getEnableSessionCreation();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getEnabledCipherSuites() {
        return this.zzarj.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getEnabledProtocols() {
        return this.zzarj.getEnabledProtocols();
    }

    @Override // java.net.Socket
    public final InetAddress getInetAddress() {
        return this.zzarj.getInetAddress();
    }

    @Override // java.net.Socket
    public final InputStream getInputStream() {
        return this.zzarj.getInputStream();
    }

    @Override // java.net.Socket
    public final boolean getKeepAlive() {
        return this.zzarj.getKeepAlive();
    }

    @Override // java.net.Socket
    public final InetAddress getLocalAddress() {
        return this.zzarj.getLocalAddress();
    }

    @Override // java.net.Socket
    public final int getLocalPort() {
        return this.zzarj.getLocalPort();
    }

    @Override // java.net.Socket
    public final SocketAddress getLocalSocketAddress() {
        return this.zzarj.getLocalSocketAddress();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getNeedClientAuth() {
        return this.zzarj.getNeedClientAuth();
    }

    @Override // java.net.Socket
    public final boolean getOOBInline() {
        return this.zzarj.getOOBInline();
    }

    @Override // java.net.Socket
    public final OutputStream getOutputStream() {
        return this.zzarj.getOutputStream();
    }

    @Override // java.net.Socket
    public final int getPort() {
        return this.zzarj.getPort();
    }

    @Override // java.net.Socket
    public final synchronized int getReceiveBufferSize() {
        return this.zzarj.getReceiveBufferSize();
    }

    @Override // java.net.Socket
    public final SocketAddress getRemoteSocketAddress() {
        return this.zzarj.getRemoteSocketAddress();
    }

    @Override // java.net.Socket
    public final boolean getReuseAddress() {
        return this.zzarj.getReuseAddress();
    }

    @Override // java.net.Socket
    public final synchronized int getSendBufferSize() {
        return this.zzarj.getSendBufferSize();
    }

    @Override // javax.net.ssl.SSLSocket
    public final SSLSession getSession() {
        return this.zzarj.getSession();
    }

    @Override // java.net.Socket
    public final int getSoLinger() {
        return this.zzarj.getSoLinger();
    }

    @Override // java.net.Socket
    public final synchronized int getSoTimeout() {
        return this.zzarj.getSoTimeout();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getSupportedCipherSuites() {
        return this.zzarj.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getSupportedProtocols() {
        return this.zzarj.getSupportedProtocols();
    }

    @Override // java.net.Socket
    public final boolean getTcpNoDelay() {
        return this.zzarj.getTcpNoDelay();
    }

    @Override // java.net.Socket
    public final int getTrafficClass() {
        return this.zzarj.getTrafficClass();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getUseClientMode() {
        return this.zzarj.getUseClientMode();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getWantClientAuth() {
        return this.zzarj.getWantClientAuth();
    }

    @Override // java.net.Socket
    public final boolean isBound() {
        return this.zzarj.isBound();
    }

    @Override // java.net.Socket
    public final boolean isClosed() {
        return this.zzarj.isClosed();
    }

    @Override // java.net.Socket
    public final boolean isConnected() {
        return this.zzarj.isConnected();
    }

    @Override // java.net.Socket
    public final boolean isInputShutdown() {
        return this.zzarj.isInputShutdown();
    }

    @Override // java.net.Socket
    public final boolean isOutputShutdown() {
        return this.zzarj.isOutputShutdown();
    }

    @Override // javax.net.ssl.SSLSocket
    public final void removeHandshakeCompletedListener(HandshakeCompletedListener handshakeCompletedListener) {
        this.zzarj.removeHandshakeCompletedListener(handshakeCompletedListener);
    }

    @Override // java.net.Socket
    public final void sendUrgentData(int i16) throws IOException {
        this.zzarj.sendUrgentData(i16);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnableSessionCreation(boolean z16) {
        this.zzarj.setEnableSessionCreation(z16);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnabledCipherSuites(String[] strArr) {
        this.zzarj.setEnabledCipherSuites(strArr);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnabledProtocols(String[] strArr) {
        if (strArr != null && Arrays.asList(strArr).contains("SSLv3")) {
            ArrayList arrayList = new ArrayList(Arrays.asList(this.zzarj.getEnabledProtocols()));
            if (arrayList.size() > 1) {
                arrayList.remove("SSLv3");
            }
            strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        this.zzarj.setEnabledProtocols(strArr);
    }

    @Override // java.net.Socket
    public final void setKeepAlive(boolean z16) throws SocketException {
        this.zzarj.setKeepAlive(z16);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setNeedClientAuth(boolean z16) {
        this.zzarj.setNeedClientAuth(z16);
    }

    @Override // java.net.Socket
    public final void setOOBInline(boolean z16) throws SocketException {
        this.zzarj.setOOBInline(z16);
    }

    @Override // java.net.Socket
    public final void setPerformancePreferences(int i16, int i17, int i18) {
        this.zzarj.setPerformancePreferences(i16, i17, i18);
    }

    @Override // java.net.Socket
    public final synchronized void setReceiveBufferSize(int i16) {
        this.zzarj.setReceiveBufferSize(i16);
    }

    @Override // java.net.Socket
    public final void setReuseAddress(boolean z16) throws SocketException {
        this.zzarj.setReuseAddress(z16);
    }

    @Override // java.net.Socket
    public final synchronized void setSendBufferSize(int i16) {
        this.zzarj.setSendBufferSize(i16);
    }

    @Override // java.net.Socket
    public final void setSoLinger(boolean z16, int i16) throws SocketException {
        this.zzarj.setSoLinger(z16, i16);
    }

    @Override // java.net.Socket
    public final synchronized void setSoTimeout(int i16) {
        this.zzarj.setSoTimeout(i16);
    }

    @Override // java.net.Socket
    public final void setTcpNoDelay(boolean z16) throws SocketException {
        this.zzarj.setTcpNoDelay(z16);
    }

    @Override // java.net.Socket
    public final void setTrafficClass(int i16) throws SocketException {
        this.zzarj.setTrafficClass(i16);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setUseClientMode(boolean z16) {
        this.zzarj.setUseClientMode(z16);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setWantClientAuth(boolean z16) {
        this.zzarj.setWantClientAuth(z16);
    }

    @Override // java.net.Socket
    public final void shutdownInput() throws IOException {
        this.zzarj.shutdownInput();
    }

    @Override // java.net.Socket
    public final void shutdownOutput() throws IOException {
        this.zzarj.shutdownOutput();
    }

    @Override // javax.net.ssl.SSLSocket
    public final void startHandshake() throws IOException {
        this.zzarj.startHandshake();
    }

    @Override // javax.net.ssl.SSLSocket, java.net.Socket
    public final String toString() {
        return this.zzarj.toString();
    }

    @Override // java.net.Socket
    public final void connect(SocketAddress socketAddress, int i16) throws IOException {
        this.zzarj.connect(socketAddress, i16);
    }
}
