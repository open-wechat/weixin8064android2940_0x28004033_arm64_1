package com.tencent.mm.network;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;

/* loaded from: classes8.dex */
public abstract class y2 {
    public static final Object a(Object obj, Object obj2, di5.l lVar) throws IOException {
        InputStream inputStream = null;
        try {
            obj2 = lVar.invoke(obj);
            try {
                if (obj instanceof URLConnection) {
                    inputStream = ((URLConnection) obj).getInputStream();
                } else if (obj instanceof i2) {
                    inputStream = ((i2) obj).f67909a.getInputStream();
                } else if (obj instanceof f2) {
                    inputStream = ((f2) obj).getInputStream();
                } else if (obj instanceof h2) {
                    inputStream = ((h2) obj).getInputStream();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable th6) {
            if (obj2 == null) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    try {
                        if (obj instanceof URLConnection) {
                            inputStream = ((URLConnection) obj).getInputStream();
                        } else if (obj instanceof i2) {
                            inputStream = ((i2) obj).f67909a.getInputStream();
                        } else if (obj instanceof f2) {
                            inputStream = ((f2) obj).getInputStream();
                        } else if (obj instanceof h2) {
                            inputStream = ((h2) obj).getInputStream();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (Throwable unused2) {
                    }
                    if (obj instanceof HttpURLConnection) {
                        ((HttpURLConnection) obj).disconnect();
                        throw th7;
                    }
                    if (obj instanceof i2) {
                        ((i2) obj).a();
                        throw th7;
                    }
                    if (obj instanceof f2) {
                        ((f2) obj).disconnect();
                        throw th7;
                    }
                    if (!(obj instanceof h2)) {
                        throw th7;
                    }
                    ((h2) obj).getClass();
                    throw th7;
                }
            }
            try {
                if (obj instanceof URLConnection) {
                    inputStream = ((URLConnection) obj).getInputStream();
                } else if (obj instanceof i2) {
                    inputStream = ((i2) obj).f67909a.getInputStream();
                } else if (obj instanceof f2) {
                    inputStream = ((f2) obj).getInputStream();
                } else if (obj instanceof h2) {
                    inputStream = ((h2) obj).getInputStream();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable unused3) {
            }
            if (!(obj instanceof HttpURLConnection)) {
                if (!(obj instanceof i2)) {
                    if (!(obj instanceof f2)) {
                        if (obj instanceof h2) {
                        }
                    }
                }
            }
        }
        if (obj instanceof HttpURLConnection) {
            ((HttpURLConnection) obj).disconnect();
        } else if (obj instanceof i2) {
            ((i2) obj).a();
        } else if (obj instanceof f2) {
            ((f2) obj).disconnect();
        } else if (obj instanceof h2) {
            ((h2) obj).getClass();
        }
        return obj2;
    }
}
