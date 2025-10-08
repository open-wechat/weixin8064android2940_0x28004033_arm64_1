package dm;

/* loaded from: classes14.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public String f214921a;
    public long field_finishedLength;
    public boolean field_isUploadTask = false;
    public boolean field_mtlnotify;
    public int field_status;
    public long field_toltalLength;

    public String toString() {
        return String.format("id:%s total:%d finLen:%d status:%d,mtl:%b, upload:%b", this.f214921a, Long.valueOf(this.field_toltalLength), Long.valueOf(this.field_finishedLength), Integer.valueOf(this.field_status), Boolean.valueOf(this.field_mtlnotify), Boolean.valueOf(this.field_isUploadTask));
    }
}
