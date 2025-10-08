package com.tencent.map.lib.models;

/* loaded from: classes11.dex */
public class MapTileID {
    private int dataSource;
    private int priority;
    private int tileTag;
    private String url;

    /* renamed from: x, reason: collision with root package name */
    private int f30114x;

    /* renamed from: y, reason: collision with root package name */
    private int f30115y;

    /* renamed from: z, reason: collision with root package name */
    private int f30116z;

    public DataSource getDataSource() {
        return DataSource.get(this.dataSource);
    }

    public DownloadPriority getPriority() {
        return DownloadPriority.get(this.priority);
    }

    public int getTileTag() {
        return this.tileTag;
    }

    public String getUrl() {
        return this.url;
    }

    public int getX() {
        return this.f30114x;
    }

    public int getY() {
        return this.f30115y;
    }

    public int getZ() {
        return this.f30116z;
    }

    public String toString() {
        return "MapTileID{x=" + this.f30114x + ", y=" + this.f30115y + ", z=" + this.f30116z + ", url='" + this.url + "', priority=" + this.priority + ", dataSource=" + this.dataSource + ", tileTag=" + this.tileTag + '}';
    }
}
