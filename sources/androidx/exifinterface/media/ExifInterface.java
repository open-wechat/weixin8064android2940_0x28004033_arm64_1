package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k;
import com.tencent.mm.plugin.appbrand.jsapi.media.a4;
import com.tencent.mm.plugin.appbrand.jsapi.yd;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.wxmm.v2encoder;
import e81.n;
import io.flutter.embedding.android.KeyboardMap;
import j61.d2;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import u51.z;

/* loaded from: classes11.dex */
public class ExifInterface {
    public static final short ALTITUDE_ABOVE_SEA_LEVEL = 0;
    public static final short ALTITUDE_BELOW_SEA_LEVEL = 1;
    static final Charset ASCII;
    static final short BYTE_ALIGN_II = 18761;
    static final short BYTE_ALIGN_MM = 19789;
    public static final int COLOR_SPACE_S_RGB = 1;
    public static final int COLOR_SPACE_UNCALIBRATED = 65535;
    public static final short CONTRAST_HARD = 2;
    public static final short CONTRAST_NORMAL = 0;
    public static final short CONTRAST_SOFT = 1;
    public static final int DATA_DEFLATE_ZIP = 8;
    public static final int DATA_HUFFMAN_COMPRESSED = 2;
    public static final int DATA_JPEG = 6;
    public static final int DATA_JPEG_COMPRESSED = 7;
    public static final int DATA_LOSSY_JPEG = 34892;
    public static final int DATA_PACK_BITS_COMPRESSED = 32773;
    public static final int DATA_UNCOMPRESSED = 1;
    private static final Pattern DATETIME_PRIMARY_FORMAT_PATTERN;
    private static final Pattern DATETIME_SECONDARY_FORMAT_PATTERN;
    private static final int DATETIME_VALUE_STRING_LENGTH = 19;
    private static final d[] EXIF_POINTER_TAGS;
    static final d[][] EXIF_TAGS;
    public static final short EXPOSURE_MODE_AUTO = 0;
    public static final short EXPOSURE_MODE_AUTO_BRACKET = 2;
    public static final short EXPOSURE_MODE_MANUAL = 1;
    public static final short EXPOSURE_PROGRAM_ACTION = 6;
    public static final short EXPOSURE_PROGRAM_APERTURE_PRIORITY = 3;
    public static final short EXPOSURE_PROGRAM_CREATIVE = 5;
    public static final short EXPOSURE_PROGRAM_LANDSCAPE_MODE = 8;
    public static final short EXPOSURE_PROGRAM_MANUAL = 1;
    public static final short EXPOSURE_PROGRAM_NORMAL = 2;
    public static final short EXPOSURE_PROGRAM_NOT_DEFINED = 0;
    public static final short EXPOSURE_PROGRAM_PORTRAIT_MODE = 7;
    public static final short EXPOSURE_PROGRAM_SHUTTER_PRIORITY = 4;
    public static final short FILE_SOURCE_DSC = 3;
    public static final short FILE_SOURCE_OTHER = 0;
    public static final short FILE_SOURCE_REFLEX_SCANNER = 2;
    public static final short FILE_SOURCE_TRANSPARENT_SCANNER = 1;
    public static final short FLAG_FLASH_FIRED = 1;
    public static final short FLAG_FLASH_MODE_AUTO = 24;
    public static final short FLAG_FLASH_MODE_COMPULSORY_FIRING = 8;
    public static final short FLAG_FLASH_MODE_COMPULSORY_SUPPRESSION = 16;
    public static final short FLAG_FLASH_NO_FLASH_FUNCTION = 32;
    public static final short FLAG_FLASH_RED_EYE_SUPPORTED = 64;
    public static final short FLAG_FLASH_RETURN_LIGHT_DETECTED = 6;
    public static final short FLAG_FLASH_RETURN_LIGHT_NOT_DETECTED = 4;
    public static final short FORMAT_CHUNKY = 1;
    public static final short FORMAT_PLANAR = 2;
    public static final short GAIN_CONTROL_HIGH_GAIN_DOWN = 4;
    public static final short GAIN_CONTROL_HIGH_GAIN_UP = 2;
    public static final short GAIN_CONTROL_LOW_GAIN_DOWN = 3;
    public static final short GAIN_CONTROL_LOW_GAIN_UP = 1;
    public static final short GAIN_CONTROL_NONE = 0;
    public static final String GPS_DIRECTION_MAGNETIC = "M";
    public static final String GPS_DIRECTION_TRUE = "T";
    public static final String GPS_DISTANCE_KILOMETERS = "K";
    public static final String GPS_DISTANCE_MILES = "M";
    public static final String GPS_DISTANCE_NAUTICAL_MILES = "N";
    public static final String GPS_MEASUREMENT_2D = "2";
    public static final String GPS_MEASUREMENT_3D = "3";
    public static final short GPS_MEASUREMENT_DIFFERENTIAL_CORRECTED = 1;
    public static final String GPS_MEASUREMENT_INTERRUPTED = "V";
    public static final String GPS_MEASUREMENT_IN_PROGRESS = "A";
    public static final short GPS_MEASUREMENT_NO_DIFFERENTIAL = 0;
    public static final String GPS_SPEED_KILOMETERS_PER_HOUR = "K";
    public static final String GPS_SPEED_KNOTS = "N";
    public static final String GPS_SPEED_MILES_PER_HOUR = "M";
    private static final Pattern GPS_TIMESTAMP_PATTERN;
    static final byte[] IDENTIFIER_EXIF_APP1;
    private static final byte[] IDENTIFIER_XMP_APP1;
    private static final d[] IFD_EXIF_TAGS;
    private static final int IFD_FORMAT_BYTE = 1;
    private static final int IFD_FORMAT_DOUBLE = 12;
    private static final int IFD_FORMAT_IFD = 13;
    private static final int IFD_FORMAT_SBYTE = 6;
    private static final int IFD_FORMAT_SINGLE = 11;
    private static final int IFD_FORMAT_SLONG = 9;
    private static final int IFD_FORMAT_SRATIONAL = 10;
    private static final int IFD_FORMAT_SSHORT = 8;
    private static final int IFD_FORMAT_STRING = 2;
    private static final int IFD_FORMAT_ULONG = 4;
    private static final int IFD_FORMAT_UNDEFINED = 7;
    private static final int IFD_FORMAT_URATIONAL = 5;
    private static final int IFD_FORMAT_USHORT = 3;
    private static final d[] IFD_GPS_TAGS;
    private static final d[] IFD_INTEROPERABILITY_TAGS;
    private static final int IFD_OFFSET = 8;
    private static final d[] IFD_THUMBNAIL_TAGS;
    private static final d[] IFD_TIFF_TAGS;
    private static final int IFD_TYPE_EXIF = 1;
    private static final int IFD_TYPE_GPS = 2;
    private static final int IFD_TYPE_INTEROPERABILITY = 3;
    private static final int IFD_TYPE_ORF_CAMERA_SETTINGS = 7;
    private static final int IFD_TYPE_ORF_IMAGE_PROCESSING = 8;
    private static final int IFD_TYPE_ORF_MAKER_NOTE = 6;
    private static final int IFD_TYPE_PEF = 9;
    static final int IFD_TYPE_PREVIEW = 5;
    static final int IFD_TYPE_PRIMARY = 0;
    static final int IFD_TYPE_THUMBNAIL = 4;
    static final int IMAGE_TYPE_ARW = 1;
    static final int IMAGE_TYPE_CR2 = 2;
    static final int IMAGE_TYPE_DNG = 3;
    static final int IMAGE_TYPE_HEIF = 12;
    static final int IMAGE_TYPE_JPEG = 4;
    static final int IMAGE_TYPE_NEF = 5;
    static final int IMAGE_TYPE_NRW = 6;
    static final int IMAGE_TYPE_ORF = 7;
    static final int IMAGE_TYPE_PEF = 8;
    static final int IMAGE_TYPE_PNG = 13;
    static final int IMAGE_TYPE_RAF = 9;
    static final int IMAGE_TYPE_RW2 = 10;
    static final int IMAGE_TYPE_SRW = 11;
    static final int IMAGE_TYPE_UNKNOWN = 0;
    static final int IMAGE_TYPE_WEBP = 14;
    public static final String LATITUDE_NORTH = "N";
    public static final String LATITUDE_SOUTH = "S";
    public static final short LIGHT_SOURCE_CLOUDY_WEATHER = 10;
    public static final short LIGHT_SOURCE_COOL_WHITE_FLUORESCENT = 14;
    public static final short LIGHT_SOURCE_D50 = 23;
    public static final short LIGHT_SOURCE_D55 = 20;
    public static final short LIGHT_SOURCE_D65 = 21;
    public static final short LIGHT_SOURCE_D75 = 22;
    public static final short LIGHT_SOURCE_DAYLIGHT = 1;
    public static final short LIGHT_SOURCE_DAYLIGHT_FLUORESCENT = 12;
    public static final short LIGHT_SOURCE_DAY_WHITE_FLUORESCENT = 13;
    public static final short LIGHT_SOURCE_FINE_WEATHER = 9;
    public static final short LIGHT_SOURCE_FLASH = 4;
    public static final short LIGHT_SOURCE_FLUORESCENT = 2;
    public static final short LIGHT_SOURCE_ISO_STUDIO_TUNGSTEN = 24;
    public static final short LIGHT_SOURCE_OTHER = 255;
    public static final short LIGHT_SOURCE_SHADE = 11;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_A = 17;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_B = 18;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_C = 19;
    public static final short LIGHT_SOURCE_TUNGSTEN = 3;
    public static final short LIGHT_SOURCE_UNKNOWN = 0;
    public static final short LIGHT_SOURCE_WARM_WHITE_FLUORESCENT = 16;
    public static final short LIGHT_SOURCE_WHITE_FLUORESCENT = 15;
    public static final String LONGITUDE_EAST = "E";
    public static final String LONGITUDE_WEST = "W";
    static final byte MARKER_APP1 = -31;
    private static final byte MARKER_COM = -2;
    static final byte MARKER_EOI = -39;
    private static final byte MARKER_SOF0 = -64;
    private static final byte MARKER_SOF1 = -63;
    private static final byte MARKER_SOF10 = -54;
    private static final byte MARKER_SOF11 = -53;
    private static final byte MARKER_SOF13 = -51;
    private static final byte MARKER_SOF14 = -50;
    private static final byte MARKER_SOF15 = -49;
    private static final byte MARKER_SOF2 = -62;
    private static final byte MARKER_SOF3 = -61;
    private static final byte MARKER_SOF5 = -59;
    private static final byte MARKER_SOF6 = -58;
    private static final byte MARKER_SOF7 = -57;
    private static final byte MARKER_SOF9 = -55;
    private static final byte MARKER_SOS = -38;
    private static final int MAX_THUMBNAIL_SIZE = 512;
    public static final short METERING_MODE_AVERAGE = 1;
    public static final short METERING_MODE_CENTER_WEIGHT_AVERAGE = 2;
    public static final short METERING_MODE_MULTI_SPOT = 4;
    public static final short METERING_MODE_OTHER = 255;
    public static final short METERING_MODE_PARTIAL = 6;
    public static final short METERING_MODE_PATTERN = 5;
    public static final short METERING_MODE_SPOT = 3;
    public static final short METERING_MODE_UNKNOWN = 0;
    private static final Pattern NON_ZERO_TIME_PATTERN;
    private static final d[] ORF_CAMERA_SETTINGS_TAGS;
    private static final d[] ORF_IMAGE_PROCESSING_TAGS;
    private static final int ORF_MAKER_NOTE_HEADER_1_SIZE = 8;
    private static final int ORF_MAKER_NOTE_HEADER_2_SIZE = 12;
    private static final d[] ORF_MAKER_NOTE_TAGS;
    private static final short ORF_SIGNATURE_1 = 20306;
    private static final short ORF_SIGNATURE_2 = 21330;
    public static final int ORIENTATION_FLIP_HORIZONTAL = 2;
    public static final int ORIENTATION_FLIP_VERTICAL = 4;
    public static final int ORIENTATION_NORMAL = 1;
    public static final int ORIENTATION_ROTATE_180 = 3;
    public static final int ORIENTATION_ROTATE_270 = 8;
    public static final int ORIENTATION_ROTATE_90 = 6;
    public static final int ORIENTATION_TRANSPOSE = 5;
    public static final int ORIENTATION_TRANSVERSE = 7;
    public static final int ORIENTATION_UNDEFINED = 0;
    public static final int ORIGINAL_RESOLUTION_IMAGE = 0;
    private static final int PEF_MAKER_NOTE_SKIP_SIZE = 6;
    private static final String PEF_SIGNATURE = "PENTAX";
    private static final d[] PEF_TAGS;
    public static final int PHOTOMETRIC_INTERPRETATION_BLACK_IS_ZERO = 1;
    public static final int PHOTOMETRIC_INTERPRETATION_RGB = 2;
    public static final int PHOTOMETRIC_INTERPRETATION_WHITE_IS_ZERO = 0;
    public static final int PHOTOMETRIC_INTERPRETATION_YCBCR = 6;
    private static final int PNG_CHUNK_CRC_BYTE_LENGTH = 4;
    private static final int PNG_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final int RAF_OFFSET_TO_JPEG_IMAGE_OFFSET = 84;
    private static final String RAF_SIGNATURE = "FUJIFILMCCD-RAW";
    public static final int REDUCED_RESOLUTION_IMAGE = 1;
    public static final short RENDERED_PROCESS_CUSTOM = 1;
    public static final short RENDERED_PROCESS_NORMAL = 0;
    public static final short RESOLUTION_UNIT_CENTIMETERS = 3;
    public static final short RESOLUTION_UNIT_INCHES = 2;
    private static final short RW2_SIGNATURE = 85;
    public static final short SATURATION_HIGH = 0;
    public static final short SATURATION_LOW = 0;
    public static final short SATURATION_NORMAL = 0;
    public static final short SCENE_CAPTURE_TYPE_LANDSCAPE = 1;
    public static final short SCENE_CAPTURE_TYPE_NIGHT = 3;
    public static final short SCENE_CAPTURE_TYPE_PORTRAIT = 2;
    public static final short SCENE_CAPTURE_TYPE_STANDARD = 0;
    public static final short SCENE_TYPE_DIRECTLY_PHOTOGRAPHED = 1;
    public static final short SENSITIVITY_TYPE_ISO_SPEED = 3;
    public static final short SENSITIVITY_TYPE_REI = 2;
    public static final short SENSITIVITY_TYPE_REI_AND_ISO = 6;
    public static final short SENSITIVITY_TYPE_SOS = 1;
    public static final short SENSITIVITY_TYPE_SOS_AND_ISO = 5;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI = 4;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI_AND_ISO = 7;
    public static final short SENSITIVITY_TYPE_UNKNOWN = 0;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL = 5;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL_LINEAR = 8;
    public static final short SENSOR_TYPE_NOT_DEFINED = 1;
    public static final short SENSOR_TYPE_ONE_CHIP = 2;
    public static final short SENSOR_TYPE_THREE_CHIP = 4;
    public static final short SENSOR_TYPE_TRILINEAR = 7;
    public static final short SENSOR_TYPE_TWO_CHIP = 3;
    public static final short SHARPNESS_HARD = 2;
    public static final short SHARPNESS_NORMAL = 0;
    public static final short SHARPNESS_SOFT = 1;
    private static final int SIGNATURE_CHECK_SIZE = 5000;
    private static final int SKIP_BUFFER_SIZE = 8192;
    public static final int STREAM_TYPE_EXIF_DATA_ONLY = 1;
    public static final int STREAM_TYPE_FULL_IMAGE_DATA = 0;
    public static final short SUBJECT_DISTANCE_RANGE_CLOSE_VIEW = 2;
    public static final short SUBJECT_DISTANCE_RANGE_DISTANT_VIEW = 3;
    public static final short SUBJECT_DISTANCE_RANGE_MACRO = 1;
    public static final short SUBJECT_DISTANCE_RANGE_UNKNOWN = 0;
    public static final String TAG_APERTURE_VALUE = "ApertureValue";
    public static final String TAG_ARTIST = "Artist";
    public static final String TAG_BITS_PER_SAMPLE = "BitsPerSample";
    public static final String TAG_BODY_SERIAL_NUMBER = "BodySerialNumber";
    public static final String TAG_BRIGHTNESS_VALUE = "BrightnessValue";

    @Deprecated
    public static final String TAG_CAMARA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CAMERA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CFA_PATTERN = "CFAPattern";
    public static final String TAG_COLOR_SPACE = "ColorSpace";
    public static final String TAG_COMPONENTS_CONFIGURATION = "ComponentsConfiguration";
    public static final String TAG_COMPRESSED_BITS_PER_PIXEL = "CompressedBitsPerPixel";
    public static final String TAG_COMPRESSION = "Compression";
    public static final String TAG_CONTRAST = "Contrast";
    public static final String TAG_COPYRIGHT = "Copyright";
    public static final String TAG_CUSTOM_RENDERED = "CustomRendered";
    public static final String TAG_DATETIME = "DateTime";
    public static final String TAG_DATETIME_DIGITIZED = "DateTimeDigitized";
    public static final String TAG_DATETIME_ORIGINAL = "DateTimeOriginal";
    public static final String TAG_DEFAULT_CROP_SIZE = "DefaultCropSize";
    public static final String TAG_DEVICE_SETTING_DESCRIPTION = "DeviceSettingDescription";
    public static final String TAG_DIGITAL_ZOOM_RATIO = "DigitalZoomRatio";
    public static final String TAG_DNG_VERSION = "DNGVersion";
    private static final String TAG_EXIF_IFD_POINTER = "ExifIFDPointer";
    public static final String TAG_EXIF_VERSION = "ExifVersion";
    public static final String TAG_EXPOSURE_BIAS_VALUE = "ExposureBiasValue";
    public static final String TAG_EXPOSURE_INDEX = "ExposureIndex";
    public static final String TAG_EXPOSURE_MODE = "ExposureMode";
    public static final String TAG_EXPOSURE_PROGRAM = "ExposureProgram";
    public static final String TAG_EXPOSURE_TIME = "ExposureTime";
    public static final String TAG_FILE_SOURCE = "FileSource";
    public static final String TAG_FLASH = "Flash";
    public static final String TAG_FLASHPIX_VERSION = "FlashpixVersion";
    public static final String TAG_FLASH_ENERGY = "FlashEnergy";
    public static final String TAG_FOCAL_LENGTH = "FocalLength";
    public static final String TAG_FOCAL_LENGTH_IN_35MM_FILM = "FocalLengthIn35mmFilm";
    public static final String TAG_FOCAL_PLANE_RESOLUTION_UNIT = "FocalPlaneResolutionUnit";
    public static final String TAG_FOCAL_PLANE_X_RESOLUTION = "FocalPlaneXResolution";
    public static final String TAG_FOCAL_PLANE_Y_RESOLUTION = "FocalPlaneYResolution";
    public static final String TAG_F_NUMBER = "FNumber";
    public static final String TAG_GAIN_CONTROL = "GainControl";
    public static final String TAG_GAMMA = "Gamma";
    public static final String TAG_GPS_ALTITUDE = "GPSAltitude";
    public static final String TAG_GPS_ALTITUDE_REF = "GPSAltitudeRef";
    public static final String TAG_GPS_AREA_INFORMATION = "GPSAreaInformation";
    public static final String TAG_GPS_DATESTAMP = "GPSDateStamp";
    public static final String TAG_GPS_DEST_BEARING = "GPSDestBearing";
    public static final String TAG_GPS_DEST_BEARING_REF = "GPSDestBearingRef";
    public static final String TAG_GPS_DEST_DISTANCE = "GPSDestDistance";
    public static final String TAG_GPS_DEST_DISTANCE_REF = "GPSDestDistanceRef";
    public static final String TAG_GPS_DEST_LATITUDE = "GPSDestLatitude";
    public static final String TAG_GPS_DEST_LATITUDE_REF = "GPSDestLatitudeRef";
    public static final String TAG_GPS_DEST_LONGITUDE = "GPSDestLongitude";
    public static final String TAG_GPS_DEST_LONGITUDE_REF = "GPSDestLongitudeRef";
    public static final String TAG_GPS_DIFFERENTIAL = "GPSDifferential";
    public static final String TAG_GPS_DOP = "GPSDOP";
    public static final String TAG_GPS_H_POSITIONING_ERROR = "GPSHPositioningError";
    public static final String TAG_GPS_IMG_DIRECTION = "GPSImgDirection";
    public static final String TAG_GPS_IMG_DIRECTION_REF = "GPSImgDirectionRef";
    private static final String TAG_GPS_INFO_IFD_POINTER = "GPSInfoIFDPointer";
    public static final String TAG_GPS_LATITUDE = "GPSLatitude";
    public static final String TAG_GPS_LATITUDE_REF = "GPSLatitudeRef";
    public static final String TAG_GPS_LONGITUDE = "GPSLongitude";
    public static final String TAG_GPS_LONGITUDE_REF = "GPSLongitudeRef";
    public static final String TAG_GPS_MAP_DATUM = "GPSMapDatum";
    public static final String TAG_GPS_MEASURE_MODE = "GPSMeasureMode";
    public static final String TAG_GPS_PROCESSING_METHOD = "GPSProcessingMethod";
    public static final String TAG_GPS_SATELLITES = "GPSSatellites";
    public static final String TAG_GPS_SPEED = "GPSSpeed";
    public static final String TAG_GPS_SPEED_REF = "GPSSpeedRef";
    public static final String TAG_GPS_STATUS = "GPSStatus";
    public static final String TAG_GPS_TIMESTAMP = "GPSTimeStamp";
    public static final String TAG_GPS_TRACK = "GPSTrack";
    public static final String TAG_GPS_TRACK_REF = "GPSTrackRef";
    public static final String TAG_GPS_VERSION_ID = "GPSVersionID";
    public static final String TAG_IMAGE_DESCRIPTION = "ImageDescription";
    public static final String TAG_IMAGE_LENGTH = "ImageLength";
    public static final String TAG_IMAGE_UNIQUE_ID = "ImageUniqueID";
    public static final String TAG_IMAGE_WIDTH = "ImageWidth";
    private static final String TAG_INTEROPERABILITY_IFD_POINTER = "InteroperabilityIFDPointer";
    public static final String TAG_INTEROPERABILITY_INDEX = "InteroperabilityIndex";
    public static final String TAG_ISO_SPEED = "ISOSpeed";
    public static final String TAG_ISO_SPEED_LATITUDE_YYY = "ISOSpeedLatitudeyyy";
    public static final String TAG_ISO_SPEED_LATITUDE_ZZZ = "ISOSpeedLatitudezzz";

    @Deprecated
    public static final String TAG_ISO_SPEED_RATINGS = "ISOSpeedRatings";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT = "JPEGInterchangeFormat";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT_LENGTH = "JPEGInterchangeFormatLength";
    public static final String TAG_LENS_MAKE = "LensMake";
    public static final String TAG_LENS_MODEL = "LensModel";
    public static final String TAG_LENS_SERIAL_NUMBER = "LensSerialNumber";
    public static final String TAG_LENS_SPECIFICATION = "LensSpecification";
    public static final String TAG_LIGHT_SOURCE = "LightSource";
    public static final String TAG_MAKE = "Make";
    public static final String TAG_MAKER_NOTE = "MakerNote";
    public static final String TAG_MAX_APERTURE_VALUE = "MaxApertureValue";
    public static final String TAG_METERING_MODE = "MeteringMode";
    public static final String TAG_MODEL = "Model";
    public static final String TAG_NEW_SUBFILE_TYPE = "NewSubfileType";
    public static final String TAG_OECF = "OECF";
    public static final String TAG_OFFSET_TIME = "OffsetTime";
    public static final String TAG_OFFSET_TIME_DIGITIZED = "OffsetTimeDigitized";
    public static final String TAG_OFFSET_TIME_ORIGINAL = "OffsetTimeOriginal";
    public static final String TAG_ORF_ASPECT_FRAME = "AspectFrame";
    private static final String TAG_ORF_CAMERA_SETTINGS_IFD_POINTER = "CameraSettingsIFDPointer";
    private static final String TAG_ORF_IMAGE_PROCESSING_IFD_POINTER = "ImageProcessingIFDPointer";
    public static final String TAG_ORF_PREVIEW_IMAGE_LENGTH = "PreviewImageLength";
    public static final String TAG_ORF_PREVIEW_IMAGE_START = "PreviewImageStart";
    public static final String TAG_ORF_THUMBNAIL_IMAGE = "ThumbnailImage";
    public static final String TAG_ORIENTATION = "Orientation";
    public static final String TAG_PHOTOGRAPHIC_SENSITIVITY = "PhotographicSensitivity";
    public static final String TAG_PHOTOMETRIC_INTERPRETATION = "PhotometricInterpretation";
    public static final String TAG_PIXEL_X_DIMENSION = "PixelXDimension";
    public static final String TAG_PIXEL_Y_DIMENSION = "PixelYDimension";
    public static final String TAG_PLANAR_CONFIGURATION = "PlanarConfiguration";
    public static final String TAG_PRIMARY_CHROMATICITIES = "PrimaryChromaticities";
    private static final d TAG_RAF_IMAGE_SIZE;
    public static final String TAG_RECOMMENDED_EXPOSURE_INDEX = "RecommendedExposureIndex";
    public static final String TAG_REFERENCE_BLACK_WHITE = "ReferenceBlackWhite";
    public static final String TAG_RELATED_SOUND_FILE = "RelatedSoundFile";
    public static final String TAG_RESOLUTION_UNIT = "ResolutionUnit";
    public static final String TAG_ROWS_PER_STRIP = "RowsPerStrip";
    public static final String TAG_RW2_ISO = "ISO";
    public static final String TAG_RW2_JPG_FROM_RAW = "JpgFromRaw";
    public static final String TAG_RW2_SENSOR_BOTTOM_BORDER = "SensorBottomBorder";
    public static final String TAG_RW2_SENSOR_LEFT_BORDER = "SensorLeftBorder";
    public static final String TAG_RW2_SENSOR_RIGHT_BORDER = "SensorRightBorder";
    public static final String TAG_RW2_SENSOR_TOP_BORDER = "SensorTopBorder";
    public static final String TAG_SAMPLES_PER_PIXEL = "SamplesPerPixel";
    public static final String TAG_SATURATION = "Saturation";
    public static final String TAG_SCENE_CAPTURE_TYPE = "SceneCaptureType";
    public static final String TAG_SCENE_TYPE = "SceneType";
    public static final String TAG_SENSING_METHOD = "SensingMethod";
    public static final String TAG_SENSITIVITY_TYPE = "SensitivityType";
    public static final String TAG_SHARPNESS = "Sharpness";
    public static final String TAG_SHUTTER_SPEED_VALUE = "ShutterSpeedValue";
    public static final String TAG_SOFTWARE = "Software";
    public static final String TAG_SPATIAL_FREQUENCY_RESPONSE = "SpatialFrequencyResponse";
    public static final String TAG_SPECTRAL_SENSITIVITY = "SpectralSensitivity";
    public static final String TAG_STANDARD_OUTPUT_SENSITIVITY = "StandardOutputSensitivity";
    public static final String TAG_STRIP_BYTE_COUNTS = "StripByteCounts";
    public static final String TAG_STRIP_OFFSETS = "StripOffsets";
    public static final String TAG_SUBFILE_TYPE = "SubfileType";
    public static final String TAG_SUBJECT_AREA = "SubjectArea";
    public static final String TAG_SUBJECT_DISTANCE = "SubjectDistance";
    public static final String TAG_SUBJECT_DISTANCE_RANGE = "SubjectDistanceRange";
    public static final String TAG_SUBJECT_LOCATION = "SubjectLocation";
    public static final String TAG_SUBSEC_TIME = "SubSecTime";
    public static final String TAG_SUBSEC_TIME_DIGITIZED = "SubSecTimeDigitized";
    public static final String TAG_SUBSEC_TIME_ORIGINAL = "SubSecTimeOriginal";
    private static final String TAG_SUB_IFD_POINTER = "SubIFDPointer";
    public static final String TAG_THUMBNAIL_IMAGE_LENGTH = "ThumbnailImageLength";
    public static final String TAG_THUMBNAIL_IMAGE_WIDTH = "ThumbnailImageWidth";
    public static final String TAG_THUMBNAIL_ORIENTATION = "ThumbnailOrientation";
    public static final String TAG_TRANSFER_FUNCTION = "TransferFunction";
    public static final String TAG_USER_COMMENT = "UserComment";
    public static final String TAG_WHITE_BALANCE = "WhiteBalance";
    public static final String TAG_WHITE_POINT = "WhitePoint";
    public static final String TAG_XMP = "Xmp";
    public static final String TAG_X_RESOLUTION = "XResolution";
    public static final String TAG_Y_CB_CR_COEFFICIENTS = "YCbCrCoefficients";
    public static final String TAG_Y_CB_CR_POSITIONING = "YCbCrPositioning";
    public static final String TAG_Y_CB_CR_SUB_SAMPLING = "YCbCrSubSampling";
    public static final String TAG_Y_RESOLUTION = "YResolution";
    private static final int WEBP_CHUNK_SIZE_BYTE_LENGTH = 4;
    private static final int WEBP_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final int WEBP_CHUNK_TYPE_VP8X_DEFAULT_LENGTH = 10;
    private static final int WEBP_FILE_SIZE_BYTE_LENGTH = 4;
    private static final byte WEBP_VP8L_SIGNATURE = 47;

    @Deprecated
    public static final int WHITEBALANCE_AUTO = 0;

    @Deprecated
    public static final int WHITEBALANCE_MANUAL = 1;
    public static final short WHITE_BALANCE_AUTO = 0;
    public static final short WHITE_BALANCE_MANUAL = 1;
    public static final short Y_CB_CR_POSITIONING_CENTERED = 1;
    public static final short Y_CB_CR_POSITIONING_CO_SITED = 2;
    private static final HashMap<Integer, Integer> sExifPointerTagMap;
    private static final HashMap<Integer, d>[] sExifTagMapsForReading;
    private static final HashMap<String, d>[] sExifTagMapsForWriting;
    private static SimpleDateFormat sFormatterPrimary;
    private static SimpleDateFormat sFormatterSecondary;
    private static final HashSet<String> sTagSetForCompatibility;
    private byte _hellAccFlag_;
    private boolean mAreThumbnailStripsConsecutive;
    private AssetManager.AssetInputStream mAssetInputStream;
    private final HashMap<String, ExifAttribute>[] mAttributes;
    private Set<Integer> mAttributesOffsets;
    private ByteOrder mExifByteOrder;
    private String mFilename;
    private boolean mHasThumbnail;
    private boolean mHasThumbnailStrips;
    private boolean mIsExifDataOnly;
    private int mMimeType;
    private boolean mModified;
    private int mOffsetToExifData;
    private int mOrfMakerNoteOffset;
    private int mOrfThumbnailLength;
    private int mOrfThumbnailOffset;
    private FileDescriptor mSeekableFileDescriptor;
    private byte[] mThumbnailBytes;
    private int mThumbnailCompression;
    private int mThumbnailLength;
    private int mThumbnailOffset;
    private boolean mXmpIsFromSeparateMarker;
    private static final String TAG = "ExifInterface";
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private static final List<Integer> ROTATION_ORDER = Arrays.asList(1, 6, 3, 8);
    private static final List<Integer> FLIPPED_ROTATION_ORDER = Arrays.asList(2, 7, 4, 5);
    public static final int[] BITS_PER_SAMPLE_RGB = {8, 8, 8};
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_1 = {4};
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_2 = {8};
    static final byte MARKER = -1;
    private static final byte MARKER_SOI = -40;
    static final byte[] JPEG_SIGNATURE = {MARKER, MARKER_SOI, MARKER};
    private static final byte[] HEIF_TYPE_FTYP = {102, 116, 121, 112};
    private static final byte[] HEIF_BRAND_MIF1 = {109, 105, 102, 49};
    private static final byte[] HEIF_BRAND_HEIC = {104, 101, 105, 99};
    private static final byte[] ORF_MAKER_NOTE_HEADER_1 = {79, 76, 89, 77, 80, 0};
    private static final byte[] ORF_MAKER_NOTE_HEADER_2 = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] PNG_SIGNATURE = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] PNG_CHUNK_TYPE_EXIF = {101, 88, 73, 102};
    private static final byte[] PNG_CHUNK_TYPE_IHDR = {73, 72, 68, 82};
    private static final byte[] PNG_CHUNK_TYPE_IEND = {73, 69, 78, 68};
    private static final byte[] WEBP_SIGNATURE_1 = {82, 73, 70, 70};
    private static final byte[] WEBP_SIGNATURE_2 = {87, 69, 66, 80};
    private static final byte[] WEBP_CHUNK_TYPE_EXIF = {69, 88, 73, 70};
    static final byte START_CODE = 42;
    private static final byte[] WEBP_VP8_SIGNATURE = {-99, 1, START_CODE};
    private static final byte[] WEBP_CHUNK_TYPE_VP8X = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_VP8L = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_VP8 = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_ANIM = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_ANMF = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] IFD_FORMAT_NAMES = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] IFD_FORMAT_BYTES_PER_FORMAT = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] EXIF_ASCII_PREFIX = {65, 83, 67, 73, 73, 0, 0, 0};

    public static class ExifAttribute {
        public static final long BYTES_OFFSET_UNKNOWN = -1;
        public final byte[] bytes;
        public final long bytesOffset;
        public final int format;
        public final int numberOfComponents;

        public ExifAttribute(int i16, int i17, byte[] bArr) {
            this(i16, i17, -1L, bArr);
        }

        public static ExifAttribute createByte(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new ExifAttribute(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(ExifInterface.ASCII);
            return new ExifAttribute(1, bytes.length, bytes);
        }

        public static ExifAttribute createDouble(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d16 : dArr) {
                byteBufferWrap.putDouble(d16);
            }
            return new ExifAttribute(12, dArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute createSLong(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i16 : iArr) {
                byteBufferWrap.putInt(i16);
            }
            return new ExifAttribute(9, iArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute createSRational(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[10] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f6864a);
                byteBufferWrap.putInt((int) eVar.f6865b);
            }
            return new ExifAttribute(10, eVarArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute createString(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.ASCII);
            return new ExifAttribute(2, bytes.length, bytes);
        }

        public static ExifAttribute createULong(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j16 : jArr) {
                byteBufferWrap.putInt((int) j16);
            }
            return new ExifAttribute(4, jArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute createURational(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f6864a);
                byteBufferWrap.putInt((int) eVar.f6865b);
            }
            return new ExifAttribute(5, eVarArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute createUShort(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i16 : iArr) {
                byteBufferWrap.putShort((short) i16);
            }
            return new ExifAttribute(3, iArr.length, byteBufferWrap.array());
        }

        public double getDoubleValue(ByteOrder byteOrder) throws Throwable {
            Object value = getValue(byteOrder);
            if (value == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (value instanceof String) {
                return Double.parseDouble((String) value);
            }
            if (value instanceof long[]) {
                if (((long[]) value).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (value instanceof int[]) {
                if (((int[]) value).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (value instanceof double[]) {
                double[] dArr = (double[]) value;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(value instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) value;
            if (eVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            e eVar = eVarArr[0];
            return eVar.f6864a / eVar.f6865b;
        }

        public int getIntValue(ByteOrder byteOrder) throws Throwable {
            Object value = getValue(byteOrder);
            if (value == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (value instanceof String) {
                return Integer.parseInt((String) value);
            }
            if (value instanceof long[]) {
                long[] jArr = (long[]) value;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(value instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) value;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String getStringValue(ByteOrder byteOrder) throws Throwable {
            Object value = getValue(byteOrder);
            if (value == null) {
                return null;
            }
            if (value instanceof String) {
                return (String) value;
            }
            StringBuilder sb6 = new StringBuilder();
            int i16 = 0;
            if (value instanceof long[]) {
                long[] jArr = (long[]) value;
                while (i16 < jArr.length) {
                    sb6.append(jArr[i16]);
                    i16++;
                    if (i16 != jArr.length) {
                        sb6.append(",");
                    }
                }
                return sb6.toString();
            }
            if (value instanceof int[]) {
                int[] iArr = (int[]) value;
                while (i16 < iArr.length) {
                    sb6.append(iArr[i16]);
                    i16++;
                    if (i16 != iArr.length) {
                        sb6.append(",");
                    }
                }
                return sb6.toString();
            }
            if (value instanceof double[]) {
                double[] dArr = (double[]) value;
                while (i16 < dArr.length) {
                    sb6.append(dArr[i16]);
                    i16++;
                    if (i16 != dArr.length) {
                        sb6.append(",");
                    }
                }
                return sb6.toString();
            }
            if (!(value instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) value;
            while (i16 < eVarArr.length) {
                sb6.append(eVarArr[i16].f6864a);
                sb6.append('/');
                sb6.append(eVarArr[i16].f6865b);
                i16++;
                if (i16 != eVarArr.length) {
                    sb6.append(",");
                }
            }
            return sb6.toString();
        }

        public Object getValue(ByteOrder byteOrder) throws Throwable {
            b bVar;
            byte b16;
            byte b17;
            byte[] bArr;
            b bVar2 = null;
            try {
                bVar = new b(this.bytes);
                try {
                    bVar.f6855e = byteOrder;
                    boolean z16 = true;
                    int length = 0;
                    switch (this.format) {
                        case 1:
                        case 6:
                            byte[] bArr2 = this.bytes;
                            if (bArr2.length != 1 || (b16 = bArr2[0]) < 0 || b16 > 1) {
                                String str = new String(bArr2, ExifInterface.ASCII);
                                try {
                                    bVar.close();
                                } catch (IOException unused) {
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b16 + 48)});
                            try {
                                bVar.close();
                            } catch (IOException unused2) {
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (this.numberOfComponents >= ExifInterface.EXIF_ASCII_PREFIX.length) {
                                int i16 = 0;
                                while (true) {
                                    bArr = ExifInterface.EXIF_ASCII_PREFIX;
                                    if (i16 < bArr.length) {
                                        if (this.bytes[i16] != bArr[i16]) {
                                            z16 = false;
                                        } else {
                                            i16++;
                                        }
                                    }
                                }
                                if (z16) {
                                    length = bArr.length;
                                }
                            }
                            StringBuilder sb6 = new StringBuilder();
                            while (length < this.numberOfComponents && (b17 = this.bytes[length]) != 0) {
                                if (b17 >= 32) {
                                    sb6.append((char) b17);
                                } else {
                                    sb6.append('?');
                                }
                                length++;
                            }
                            String string = sb6.toString();
                            try {
                                bVar.close();
                            } catch (IOException unused3) {
                            }
                            return string;
                        case 3:
                            int[] iArr = new int[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                iArr[length] = bVar.readUnsignedShort();
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused4) {
                            }
                            return iArr;
                        case 4:
                            long[] jArr = new long[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                jArr[length] = bVar.readInt() & KeyboardMap.kValueMask;
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused5) {
                            }
                            return jArr;
                        case 5:
                            e[] eVarArr = new e[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                eVarArr[length] = new e(bVar.readInt() & KeyboardMap.kValueMask, bVar.readInt() & KeyboardMap.kValueMask);
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused6) {
                            }
                            return eVarArr;
                        case 8:
                            int[] iArr2 = new int[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                iArr2[length] = bVar.readShort();
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused7) {
                            }
                            return iArr2;
                        case 9:
                            int[] iArr3 = new int[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                iArr3[length] = bVar.readInt();
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused8) {
                            }
                            return iArr3;
                        case 10:
                            e[] eVarArr2 = new e[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                eVarArr2[length] = new e(bVar.readInt(), bVar.readInt());
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused9) {
                            }
                            return eVarArr2;
                        case 11:
                            double[] dArr = new double[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                dArr[length] = bVar.readFloat();
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused10) {
                            }
                            return dArr;
                        case 12:
                            double[] dArr2 = new double[this.numberOfComponents];
                            while (length < this.numberOfComponents) {
                                dArr2[length] = bVar.readDouble();
                                length++;
                            }
                            try {
                                bVar.close();
                            } catch (IOException unused11) {
                            }
                            return dArr2;
                        default:
                            try {
                                bVar.close();
                            } catch (IOException unused12) {
                            }
                            return null;
                    }
                } catch (IOException unused13) {
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (IOException unused14) {
                        }
                    }
                    return null;
                } catch (Throwable th6) {
                    th = th6;
                    bVar2 = bVar;
                    if (bVar2 != null) {
                        try {
                            bVar2.close();
                        } catch (IOException unused15) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused16) {
                bVar = null;
            } catch (Throwable th7) {
                th = th7;
            }
        }

        public int size() {
            return ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[this.format] * this.numberOfComponents;
        }

        public String toString() {
            return "(" + ExifInterface.IFD_FORMAT_NAMES[this.format] + ", data length:" + this.bytes.length + ")";
        }

        public ExifAttribute(int i16, int i17, long j16, byte[] bArr) {
            this.format = i16;
            this.numberOfComponents = i17;
            this.bytesOffset = j16;
            this.bytes = bArr;
        }

        public static ExifAttribute createDouble(double d16, ByteOrder byteOrder) {
            return createDouble(new double[]{d16}, byteOrder);
        }

        public static ExifAttribute createSLong(int i16, ByteOrder byteOrder) {
            return createSLong(new int[]{i16}, byteOrder);
        }

        public static ExifAttribute createULong(long j16, ByteOrder byteOrder) {
            return createULong(new long[]{j16}, byteOrder);
        }

        public static ExifAttribute createUShort(int i16, ByteOrder byteOrder) {
            return createUShort(new int[]{i16}, byteOrder);
        }

        public static ExifAttribute createSRational(e eVar, ByteOrder byteOrder) {
            return createSRational(new e[]{eVar}, byteOrder);
        }

        public static ExifAttribute createURational(e eVar, ByteOrder byteOrder) {
            return createURational(new e[]{eVar}, byteOrder);
        }
    }

    static {
        d[] dVarArr = {new d(TAG_NEW_SUBFILE_TYPE, 254, 4), new d(TAG_SUBFILE_TYPE, 255, 4), new d(TAG_IMAGE_WIDTH, 256, 3, 4), new d(TAG_IMAGE_LENGTH, CdnLogic.kAppTypeFestivalImage, 3, 4), new d(TAG_BITS_PER_SAMPLE, CdnLogic.kAppTypeFestivalVideo, 3), new d(TAG_COMPRESSION, 259, 3), new d(TAG_PHOTOMETRIC_INTERPRETATION, 262, 3), new d(TAG_IMAGE_DESCRIPTION, 270, 2), new d(TAG_MAKE, v51.b.CTRL_INDEX, 2), new d(TAG_MODEL, 272, 2), new d(TAG_STRIP_OFFSETS, x51.f.CTRL_INDEX, 3, 4), new d(TAG_ORIENTATION, 274, 3), new d(TAG_SAMPLES_PER_PIXEL, k.CTRL_INDEX, 3), new d(TAG_ROWS_PER_STRIP, 278, 3, 4), new d(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new d(TAG_X_RESOLUTION, 282, 5), new d(TAG_Y_RESOLUTION, yd.CTRL_INDEX, 5), new d(TAG_PLANAR_CONFIGURATION, d2.CTRL_INDEX, 3), new d(TAG_RESOLUTION_UNIT, 296, 3), new d(TAG_TRANSFER_FUNCTION, 301, 3), new d(TAG_SOFTWARE, 305, 2), new d(TAG_DATETIME, ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET, 2), new d(TAG_ARTIST, n.CTRL_INDEX, 2), new d(TAG_WHITE_POINT, e81.f.CTRL_INDEX, 5), new d(TAG_PRIMARY_CHROMATICITIES, 319, 5), new d(TAG_SUB_IFD_POINTER, 330, 4), new d(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new d(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514, 4), new d(TAG_Y_CB_CR_COEFFICIENTS, z.CTRL_INDEX, 5), new d(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new d(TAG_Y_CB_CR_POSITIONING, 531, 3), new d(TAG_REFERENCE_BLACK_WHITE, a4.CTRL_INDEX, 5), new d(TAG_COPYRIGHT, 33432, 2), new d(TAG_EXIF_IFD_POINTER, 34665, 4), new d(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new d(TAG_RW2_SENSOR_TOP_BORDER, 4, 4), new d(TAG_RW2_SENSOR_LEFT_BORDER, 5, 4), new d(TAG_RW2_SENSOR_BOTTOM_BORDER, 6, 4), new d(TAG_RW2_SENSOR_RIGHT_BORDER, 7, 4), new d(TAG_RW2_ISO, 23, 3), new d(TAG_RW2_JPG_FROM_RAW, 46, 7), new d(TAG_XMP, 700, 1)};
        IFD_TIFF_TAGS = dVarArr;
        d[] dVarArr2 = {new d(TAG_EXPOSURE_TIME, 33434, 5), new d(TAG_F_NUMBER, 33437, 5), new d(TAG_EXPOSURE_PROGRAM, 34850, 3), new d(TAG_SPECTRAL_SENSITIVITY, 34852, 2), new d(TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new d(TAG_OECF, 34856, 7), new d(TAG_SENSITIVITY_TYPE, 34864, 3), new d(TAG_STANDARD_OUTPUT_SENSITIVITY, 34865, 4), new d(TAG_RECOMMENDED_EXPOSURE_INDEX, 34866, 4), new d(TAG_ISO_SPEED, 34867, 4), new d(TAG_ISO_SPEED_LATITUDE_YYY, 34868, 4), new d(TAG_ISO_SPEED_LATITUDE_ZZZ, 34869, 4), new d(TAG_EXIF_VERSION, 36864, 2), new d(TAG_DATETIME_ORIGINAL, 36867, 2), new d(TAG_DATETIME_DIGITIZED, 36868, 2), new d(TAG_OFFSET_TIME, 36880, 2), new d(TAG_OFFSET_TIME_ORIGINAL, 36881, 2), new d(TAG_OFFSET_TIME_DIGITIZED, 36882, 2), new d(TAG_COMPONENTS_CONFIGURATION, 37121, 7), new d(TAG_COMPRESSED_BITS_PER_PIXEL, 37122, 5), new d(TAG_SHUTTER_SPEED_VALUE, 37377, 10), new d(TAG_APERTURE_VALUE, 37378, 5), new d(TAG_BRIGHTNESS_VALUE, 37379, 10), new d(TAG_EXPOSURE_BIAS_VALUE, 37380, 10), new d(TAG_MAX_APERTURE_VALUE, 37381, 5), new d(TAG_SUBJECT_DISTANCE, 37382, 5), new d(TAG_METERING_MODE, 37383, 3), new d(TAG_LIGHT_SOURCE, 37384, 3), new d(TAG_FLASH, 37385, 3), new d(TAG_FOCAL_LENGTH, 37386, 5), new d(TAG_SUBJECT_AREA, 37396, 3), new d(TAG_MAKER_NOTE, 37500, 7), new d(TAG_USER_COMMENT, 37510, 7), new d(TAG_SUBSEC_TIME, 37520, 2), new d(TAG_SUBSEC_TIME_ORIGINAL, 37521, 2), new d(TAG_SUBSEC_TIME_DIGITIZED, 37522, 2), new d(TAG_FLASHPIX_VERSION, 40960, 7), new d(TAG_COLOR_SPACE, 40961, 3), new d(TAG_PIXEL_X_DIMENSION, 40962, 3, 4), new d(TAG_PIXEL_Y_DIMENSION, 40963, 3, 4), new d(TAG_RELATED_SOUND_FILE, 40964, 2), new d(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4), new d(TAG_FLASH_ENERGY, 41483, 5), new d(TAG_SPATIAL_FREQUENCY_RESPONSE, 41484, 7), new d(TAG_FOCAL_PLANE_X_RESOLUTION, 41486, 5), new d(TAG_FOCAL_PLANE_Y_RESOLUTION, 41487, 5), new d(TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488, 3), new d(TAG_SUBJECT_LOCATION, 41492, 3), new d(TAG_EXPOSURE_INDEX, 41493, 5), new d(TAG_SENSING_METHOD, 41495, 3), new d(TAG_FILE_SOURCE, 41728, 7), new d(TAG_SCENE_TYPE, 41729, 7), new d(TAG_CFA_PATTERN, 41730, 7), new d(TAG_CUSTOM_RENDERED, 41985, 3), new d(TAG_EXPOSURE_MODE, 41986, 3), new d(TAG_WHITE_BALANCE, 41987, 3), new d(TAG_DIGITAL_ZOOM_RATIO, 41988, 5), new d(TAG_FOCAL_LENGTH_IN_35MM_FILM, 41989, 3), new d(TAG_SCENE_CAPTURE_TYPE, 41990, 3), new d(TAG_GAIN_CONTROL, 41991, 3), new d(TAG_CONTRAST, 41992, 3), new d(TAG_SATURATION, 41993, 3), new d(TAG_SHARPNESS, 41994, 3), new d(TAG_DEVICE_SETTING_DESCRIPTION, 41995, 7), new d(TAG_SUBJECT_DISTANCE_RANGE, 41996, 3), new d(TAG_IMAGE_UNIQUE_ID, 42016, 2), new d("CameraOwnerName", 42032, 2), new d(TAG_BODY_SERIAL_NUMBER, 42033, 2), new d(TAG_LENS_SPECIFICATION, 42034, 5), new d(TAG_LENS_MAKE, 42035, 2), new d(TAG_LENS_MODEL, 42036, 2), new d(TAG_GAMMA, 42240, 5), new d(TAG_DNG_VERSION, 50706, 1), new d(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
        IFD_EXIF_TAGS = dVarArr2;
        d[] dVarArr3 = {new d(TAG_GPS_VERSION_ID, 0, 1), new d(TAG_GPS_LATITUDE_REF, 1, 2), new d(TAG_GPS_LATITUDE, 2, 5, 10), new d(TAG_GPS_LONGITUDE_REF, 3, 2), new d(TAG_GPS_LONGITUDE, 4, 5, 10), new d(TAG_GPS_ALTITUDE_REF, 5, 1), new d(TAG_GPS_ALTITUDE, 6, 5), new d(TAG_GPS_TIMESTAMP, 7, 5), new d(TAG_GPS_SATELLITES, 8, 2), new d(TAG_GPS_STATUS, 9, 2), new d(TAG_GPS_MEASURE_MODE, 10, 2), new d(TAG_GPS_DOP, 11, 5), new d(TAG_GPS_SPEED_REF, 12, 2), new d(TAG_GPS_SPEED, 13, 5), new d(TAG_GPS_TRACK_REF, 14, 2), new d(TAG_GPS_TRACK, 15, 5), new d(TAG_GPS_IMG_DIRECTION_REF, 16, 2), new d(TAG_GPS_IMG_DIRECTION, 17, 5), new d(TAG_GPS_MAP_DATUM, 18, 2), new d(TAG_GPS_DEST_LATITUDE_REF, 19, 2), new d(TAG_GPS_DEST_LATITUDE, 20, 5), new d(TAG_GPS_DEST_LONGITUDE_REF, 21, 2), new d(TAG_GPS_DEST_LONGITUDE, 22, 5), new d(TAG_GPS_DEST_BEARING_REF, 23, 2), new d(TAG_GPS_DEST_BEARING, 24, 5), new d(TAG_GPS_DEST_DISTANCE_REF, 25, 2), new d(TAG_GPS_DEST_DISTANCE, 26, 5), new d(TAG_GPS_PROCESSING_METHOD, 27, 7), new d(TAG_GPS_AREA_INFORMATION, 28, 7), new d(TAG_GPS_DATESTAMP, 29, 2), new d(TAG_GPS_DIFFERENTIAL, 30, 3), new d(TAG_GPS_H_POSITIONING_ERROR, 31, 5)};
        IFD_GPS_TAGS = dVarArr3;
        d[] dVarArr4 = {new d(TAG_INTEROPERABILITY_INDEX, 1, 2)};
        IFD_INTEROPERABILITY_TAGS = dVarArr4;
        d[] dVarArr5 = {new d(TAG_NEW_SUBFILE_TYPE, 254, 4), new d(TAG_SUBFILE_TYPE, 255, 4), new d(TAG_THUMBNAIL_IMAGE_WIDTH, 256, 3, 4), new d(TAG_THUMBNAIL_IMAGE_LENGTH, CdnLogic.kAppTypeFestivalImage, 3, 4), new d(TAG_BITS_PER_SAMPLE, CdnLogic.kAppTypeFestivalVideo, 3), new d(TAG_COMPRESSION, 259, 3), new d(TAG_PHOTOMETRIC_INTERPRETATION, 262, 3), new d(TAG_IMAGE_DESCRIPTION, 270, 2), new d(TAG_MAKE, v51.b.CTRL_INDEX, 2), new d(TAG_MODEL, 272, 2), new d(TAG_STRIP_OFFSETS, x51.f.CTRL_INDEX, 3, 4), new d(TAG_THUMBNAIL_ORIENTATION, 274, 3), new d(TAG_SAMPLES_PER_PIXEL, k.CTRL_INDEX, 3), new d(TAG_ROWS_PER_STRIP, 278, 3, 4), new d(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new d(TAG_X_RESOLUTION, 282, 5), new d(TAG_Y_RESOLUTION, yd.CTRL_INDEX, 5), new d(TAG_PLANAR_CONFIGURATION, d2.CTRL_INDEX, 3), new d(TAG_RESOLUTION_UNIT, 296, 3), new d(TAG_TRANSFER_FUNCTION, 301, 3), new d(TAG_SOFTWARE, 305, 2), new d(TAG_DATETIME, ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET, 2), new d(TAG_ARTIST, n.CTRL_INDEX, 2), new d(TAG_WHITE_POINT, e81.f.CTRL_INDEX, 5), new d(TAG_PRIMARY_CHROMATICITIES, 319, 5), new d(TAG_SUB_IFD_POINTER, 330, 4), new d(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new d(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514, 4), new d(TAG_Y_CB_CR_COEFFICIENTS, z.CTRL_INDEX, 5), new d(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new d(TAG_Y_CB_CR_POSITIONING, 531, 3), new d(TAG_REFERENCE_BLACK_WHITE, a4.CTRL_INDEX, 5), new d(TAG_XMP, 700, 1), new d(TAG_COPYRIGHT, 33432, 2), new d(TAG_EXIF_IFD_POINTER, 34665, 4), new d(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new d(TAG_DNG_VERSION, 50706, 1), new d(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
        IFD_THUMBNAIL_TAGS = dVarArr5;
        TAG_RAF_IMAGE_SIZE = new d(TAG_STRIP_OFFSETS, x51.f.CTRL_INDEX, 3);
        d[] dVarArr6 = {new d(TAG_ORF_THUMBNAIL_IMAGE, 256, 7), new d(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 4), new d(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 4)};
        ORF_MAKER_NOTE_TAGS = dVarArr6;
        d[] dVarArr7 = {new d(TAG_ORF_PREVIEW_IMAGE_START, CdnLogic.kAppTypeFestivalImage, 4), new d(TAG_ORF_PREVIEW_IMAGE_LENGTH, CdnLogic.kAppTypeFestivalVideo, 4)};
        ORF_CAMERA_SETTINGS_TAGS = dVarArr7;
        d[] dVarArr8 = {new d(TAG_ORF_ASPECT_FRAME, 4371, 3)};
        ORF_IMAGE_PROCESSING_TAGS = dVarArr8;
        d[] dVarArr9 = {new d(TAG_COLOR_SPACE, 55, 3)};
        PEF_TAGS = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        EXIF_TAGS = dVarArr10;
        EXIF_POINTER_TAGS = new d[]{new d(TAG_SUB_IFD_POINTER, 330, 4), new d(TAG_EXIF_IFD_POINTER, 34665, 4), new d(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new d(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4), new d(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 1), new d(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 1)};
        sExifTagMapsForReading = new HashMap[dVarArr10.length];
        sExifTagMapsForWriting = new HashMap[dVarArr10.length];
        sTagSetForCompatibility = new HashSet<>(Arrays.asList(TAG_F_NUMBER, TAG_DIGITAL_ZOOM_RATIO, TAG_EXPOSURE_TIME, TAG_SUBJECT_DISTANCE, TAG_GPS_TIMESTAMP));
        sExifPointerTagMap = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        ASCII = charsetForName;
        IDENTIFIER_EXIF_APP1 = "Exif\u0000\u0000".getBytes(charsetForName);
        IDENTIFIER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        sFormatterPrimary = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS, locale);
        sFormatterSecondary = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i16 = 0;
        while (true) {
            d[][] dVarArr11 = EXIF_TAGS;
            if (i16 >= dVarArr11.length) {
                HashMap<Integer, Integer> map = sExifPointerTagMap;
                d[] dVarArr12 = EXIF_POINTER_TAGS;
                map.put(Integer.valueOf(dVarArr12[0].f6860a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f6860a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f6860a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f6860a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f6860a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f6860a), 8);
                NON_ZERO_TIME_PATTERN = Pattern.compile(".*[1-9].*");
                GPS_TIMESTAMP_PATTERN = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                DATETIME_PRIMARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                DATETIME_SECONDARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            sExifTagMapsForReading[i16] = new HashMap<>();
            sExifTagMapsForWriting[i16] = new HashMap<>();
            for (d dVar : dVarArr11[i16]) {
                sExifTagMapsForReading[i16].put(Integer.valueOf(dVar.f6860a), dVar);
                sExifTagMapsForWriting[i16].put(dVar.f6861b, dVar);
            }
            i16++;
        }
    }

    public ExifInterface(File file) throws Throwable {
        d[][] dVarArr = EXIF_TAGS;
        this.mAttributes = new HashMap[dVarArr.length];
        this.mAttributesOffsets = new HashSet(dVarArr.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        initForFilename(file.getAbsolutePath());
    }

    private void addDefaultValuesForCompatibility() {
        String attribute = getAttribute(TAG_DATETIME_ORIGINAL);
        if (attribute != null && getAttribute(TAG_DATETIME) == null) {
            this.mAttributes[0].put(TAG_DATETIME, ExifAttribute.createString(attribute));
        }
        if (getAttribute(TAG_IMAGE_WIDTH) == null) {
            this.mAttributes[0].put(TAG_IMAGE_WIDTH, ExifAttribute.createULong(0L, this.mExifByteOrder));
        }
        if (getAttribute(TAG_IMAGE_LENGTH) == null) {
            this.mAttributes[0].put(TAG_IMAGE_LENGTH, ExifAttribute.createULong(0L, this.mExifByteOrder));
        }
        if (getAttribute(TAG_ORIENTATION) == null) {
            this.mAttributes[0].put(TAG_ORIENTATION, ExifAttribute.createULong(0L, this.mExifByteOrder));
        }
        if (getAttribute(TAG_LIGHT_SOURCE) == null) {
            this.mAttributes[1].put(TAG_LIGHT_SOURCE, ExifAttribute.createULong(0L, this.mExifByteOrder));
        }
    }

    private String convertDecimalDegree(double d16) {
        long j16 = (long) d16;
        double d17 = d16 - j16;
        long j17 = (long) (d17 * 60.0d);
        return j16 + "/1," + j17 + "/1," + Math.round((d17 - (j17 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    private static double convertRationalLatLonToDouble(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d16 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d17 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d18 = d16 + (d17 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals(LATITUDE_SOUTH) && !str2.equals(LONGITUDE_WEST)) {
                if (!str2.equals("N") && !str2.equals(LONGITUDE_EAST)) {
                    throw new IllegalArgumentException();
                }
                return d18;
            }
            return -d18;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private void copyChunksUpToGivenChunkType(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb6 = new StringBuilder("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = ASCII;
                sb6.append(new String(bArr, charset));
                sb6.append(bArr2 == null ? "" : " or ".concat(new String(bArr2, charset)));
                throw new IOException(sb6.toString());
            }
            copyWebPChunk(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void copyWebPChunk(b bVar, c cVar, byte[] bArr) throws IOException {
        int i16 = bVar.readInt();
        cVar.write(bArr);
        cVar.b(i16);
        if (i16 % 2 == 1) {
            i16++;
        }
        i.e(bVar, cVar, i16);
    }

    private ExifAttribute getExifAttribute(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (TAG_ISO_SPEED_RATINGS.equals(str)) {
            str = TAG_PHOTOGRAPHIC_SENSITIVITY;
        }
        for (int i16 = 0; i16 < EXIF_TAGS.length; i16++) {
            ExifAttribute exifAttribute = this.mAttributes[i16].get(str);
            if (exifAttribute != null) {
                return exifAttribute;
            }
        }
        return null;
    }

    private void getHeifAttributes(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                h.a(mediaMetadataRetriever, new a(this, fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.mAttributes[0].put(TAG_IMAGE_WIDTH, ExifAttribute.createUShort(Integer.parseInt(strExtractMetadata), this.mExifByteOrder));
                }
                if (strExtractMetadata2 != null) {
                    this.mAttributes[0].put(TAG_IMAGE_LENGTH, ExifAttribute.createUShort(Integer.parseInt(strExtractMetadata2), this.mExifByteOrder));
                }
                if (strExtractMetadata3 != null) {
                    int i16 = Integer.parseInt(strExtractMetadata3);
                    this.mAttributes[0].put(TAG_ORIENTATION, ExifAttribute.createUShort(i16 != 90 ? i16 != 180 ? i16 != 270 ? 1 : 8 : 3 : 6, this.mExifByteOrder));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i17 = Integer.parseInt(strExtractMetadata4);
                    int i18 = Integer.parseInt(strExtractMetadata5);
                    if (i18 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.b(i17);
                    byte[] bArr = new byte[6];
                    if (fVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i19 = i17 + 6;
                    int i26 = i18 - 6;
                    if (!Arrays.equals(bArr, IDENTIFIER_EXIF_APP1)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i26];
                    if (fVar.read(bArr2) != i26) {
                        throw new IOException("Can't read exif");
                    }
                    this.mOffsetToExifData = i19;
                    readExifSegment(bArr2, 0);
                }
                boolean z16 = DEBUG;
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0151 A[LOOP:0: B:120:0x0024->B:197:0x0151, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0159 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void getJpegAttributes(androidx.exifinterface.media.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getJpegAttributes(androidx.exifinterface.media.b, int, int):void");
    }

    private int getMimeType(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (isJpegFormat(bArr)) {
            return 4;
        }
        if (isRafFormat(bArr)) {
            return 9;
        }
        if (isHeifFormat(bArr)) {
            return 12;
        }
        if (isOrfFormat(bArr)) {
            return 7;
        }
        if (isRw2Format(bArr)) {
            return 10;
        }
        if (isPngFormat(bArr)) {
            return 13;
        }
        return isWebpFormat(bArr) ? 14 : 0;
    }

    private void getOrfAttributes(f fVar) throws Throwable {
        int i16;
        int i17;
        getRawAttributes(fVar);
        ExifAttribute exifAttribute = this.mAttributes[1].get(TAG_MAKER_NOTE);
        if (exifAttribute != null) {
            f fVar2 = new f(exifAttribute.bytes);
            fVar2.f6855e = this.mExifByteOrder;
            byte[] bArr = ORF_MAKER_NOTE_HEADER_1;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.b(0L);
            byte[] bArr3 = ORF_MAKER_NOTE_HEADER_2;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.b(12L);
            }
            readImageFileDirectory(fVar2, 6);
            ExifAttribute exifAttribute2 = this.mAttributes[7].get(TAG_ORF_PREVIEW_IMAGE_START);
            ExifAttribute exifAttribute3 = this.mAttributes[7].get(TAG_ORF_PREVIEW_IMAGE_LENGTH);
            if (exifAttribute2 != null && exifAttribute3 != null) {
                this.mAttributes[5].put(TAG_JPEG_INTERCHANGE_FORMAT, exifAttribute2);
                this.mAttributes[5].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, exifAttribute3);
            }
            ExifAttribute exifAttribute4 = this.mAttributes[8].get(TAG_ORF_ASPECT_FRAME);
            if (exifAttribute4 != null) {
                int[] iArr = (int[]) exifAttribute4.getValue(this.mExifByteOrder);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i18 = iArr[2];
                int i19 = iArr[0];
                if (i18 <= i19 || (i16 = iArr[3]) <= (i17 = iArr[1])) {
                    return;
                }
                int i26 = (i18 - i19) + 1;
                int i27 = (i16 - i17) + 1;
                if (i26 < i27) {
                    int i28 = i26 + i27;
                    i27 = i28 - i27;
                    i26 = i28 - i27;
                }
                ExifAttribute exifAttributeCreateUShort = ExifAttribute.createUShort(i26, this.mExifByteOrder);
                ExifAttribute exifAttributeCreateUShort2 = ExifAttribute.createUShort(i27, this.mExifByteOrder);
                this.mAttributes[0].put(TAG_IMAGE_WIDTH, exifAttributeCreateUShort);
                this.mAttributes[0].put(TAG_IMAGE_LENGTH, exifAttributeCreateUShort2);
            }
        }
    }

    private void getPngAttributes(b bVar) throws Throwable {
        if (DEBUG) {
            Objects.toString(bVar);
        }
        bVar.f6855e = ByteOrder.BIG_ENDIAN;
        byte[] bArr = PNG_SIGNATURE;
        bVar.a(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int i16 = bVar.readInt();
                int i17 = length + 4;
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i18 = i17 + 4;
                if (i18 == 16 && !Arrays.equals(bArr2, PNG_CHUNK_TYPE_IHDR)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, PNG_CHUNK_TYPE_IEND)) {
                    return;
                }
                if (Arrays.equals(bArr2, PNG_CHUNK_TYPE_EXIF)) {
                    byte[] bArr3 = new byte[i16];
                    if (bVar.read(bArr3) != i16) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + i.a(bArr2));
                    }
                    int i19 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i19) {
                        this.mOffsetToExifData = i18;
                        readExifSegment(bArr3, 0);
                        validateImages();
                        setThumbnailData(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i19 + ", calculated CRC value: " + crc32.getValue());
                }
                int i26 = i16 + 4;
                bVar.a(i26);
                length = i18 + i26;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void getRafAttributes(b bVar) throws Throwable {
        if (DEBUG) {
            Objects.toString(bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i16 = ByteBuffer.wrap(bArr).getInt();
        int i17 = ByteBuffer.wrap(bArr2).getInt();
        int i18 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i17];
        bVar.a(i16 - bVar.f6856f);
        bVar.read(bArr4);
        getJpegAttributes(new b(bArr4), i16, 5);
        bVar.a(i18 - bVar.f6856f);
        bVar.f6855e = ByteOrder.BIG_ENDIAN;
        int i19 = bVar.readInt();
        for (int i26 = 0; i26 < i19; i26++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == TAG_RAF_IMAGE_SIZE.f6860a) {
                short s16 = bVar.readShort();
                short s17 = bVar.readShort();
                ExifAttribute exifAttributeCreateUShort = ExifAttribute.createUShort(s16, this.mExifByteOrder);
                ExifAttribute exifAttributeCreateUShort2 = ExifAttribute.createUShort(s17, this.mExifByteOrder);
                this.mAttributes[0].put(TAG_IMAGE_LENGTH, exifAttributeCreateUShort);
                this.mAttributes[0].put(TAG_IMAGE_WIDTH, exifAttributeCreateUShort2);
                return;
            }
            bVar.a(unsignedShort2);
        }
    }

    private void getRawAttributes(f fVar) throws Throwable {
        ExifAttribute exifAttribute;
        parseTiffHeaders(fVar);
        readImageFileDirectory(fVar, 0);
        updateImageSizeValues(fVar, 0);
        updateImageSizeValues(fVar, 5);
        updateImageSizeValues(fVar, 4);
        validateImages();
        if (this.mMimeType != 8 || (exifAttribute = this.mAttributes[1].get(TAG_MAKER_NOTE)) == null) {
            return;
        }
        f fVar2 = new f(exifAttribute.bytes);
        fVar2.f6855e = this.mExifByteOrder;
        fVar2.a(6);
        readImageFileDirectory(fVar2, 9);
        ExifAttribute exifAttribute2 = this.mAttributes[9].get(TAG_COLOR_SPACE);
        if (exifAttribute2 != null) {
            this.mAttributes[1].put(TAG_COLOR_SPACE, exifAttribute2);
        }
    }

    private void getRw2Attributes(f fVar) throws Throwable {
        if (DEBUG) {
            Objects.toString(fVar);
        }
        getRawAttributes(fVar);
        ExifAttribute exifAttribute = this.mAttributes[0].get(TAG_RW2_JPG_FROM_RAW);
        if (exifAttribute != null) {
            getJpegAttributes(new b(exifAttribute.bytes), (int) exifAttribute.bytesOffset, 5);
        }
        ExifAttribute exifAttribute2 = this.mAttributes[0].get(TAG_RW2_ISO);
        ExifAttribute exifAttribute3 = this.mAttributes[1].get(TAG_PHOTOGRAPHIC_SENSITIVITY);
        if (exifAttribute2 == null || exifAttribute3 != null) {
            return;
        }
        this.mAttributes[1].put(TAG_PHOTOGRAPHIC_SENSITIVITY, exifAttribute2);
    }

    private void getStandaloneAttributes(f fVar) throws IOException {
        byte[] bArr = IDENTIFIER_EXIF_APP1;
        fVar.a(bArr.length);
        byte[] bArr2 = new byte[fVar.available()];
        fVar.readFully(bArr2);
        this.mOffsetToExifData = bArr.length;
        readExifSegment(bArr2, 0);
    }

    private void getWebpAttributes(b bVar) throws Throwable {
        if (DEBUG) {
            Objects.toString(bVar);
        }
        bVar.f6855e = ByteOrder.LITTLE_ENDIAN;
        bVar.a(WEBP_SIGNATURE_1.length);
        int i16 = bVar.readInt() + 8;
        byte[] bArr = WEBP_SIGNATURE_2;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i17 = bVar.readInt();
                int i18 = length + 4 + 4;
                if (Arrays.equals(WEBP_CHUNK_TYPE_EXIF, bArr2)) {
                    byte[] bArr3 = new byte[i17];
                    if (bVar.read(bArr3) == i17) {
                        this.mOffsetToExifData = i18;
                        readExifSegment(bArr3, 0);
                        setThumbnailData(new b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + i.a(bArr2));
                    }
                }
                if (i17 % 2 == 1) {
                    i17++;
                }
                length = i18 + i17;
                if (length == i16) {
                    return;
                }
                if (length > i16) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(i17);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> guessDataFormat(String str) throws NumberFormatException {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairGuessDataFormat = guessDataFormat(strArrSplit[0]);
            if (((Integer) pairGuessDataFormat.first).intValue() == 2) {
                return pairGuessDataFormat;
            }
            for (int i16 = 1; i16 < strArrSplit.length; i16++) {
                Pair<Integer, Integer> pairGuessDataFormat2 = guessDataFormat(strArrSplit[i16]);
                int iIntValue = (((Integer) pairGuessDataFormat2.first).equals(pairGuessDataFormat.first) || ((Integer) pairGuessDataFormat2.second).equals(pairGuessDataFormat.first)) ? ((Integer) pairGuessDataFormat.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairGuessDataFormat.second).intValue() == -1 || !(((Integer) pairGuessDataFormat2.first).equals(pairGuessDataFormat.second) || ((Integer) pairGuessDataFormat2.second).equals(pairGuessDataFormat.second))) ? -1 : ((Integer) pairGuessDataFormat.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairGuessDataFormat = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairGuessDataFormat = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairGuessDataFormat;
        }
        if (!str.contains("/")) {
            try {
                try {
                    Long lValueOf = Long.valueOf(Long.parseLong(str));
                    return (lValueOf.longValue() < 0 || lValueOf.longValue() > 65535) ? lValueOf.longValue() < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1) : new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair<>(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j16 = (long) Double.parseDouble(strArrSplit2[0]);
                long j17 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j16 >= 0 && j17 >= 0) {
                    if (j16 <= 2147483647L && j17 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void handleThumbnailFromJfif(b bVar, HashMap map) throws Throwable {
        ExifAttribute exifAttribute = (ExifAttribute) map.get(TAG_JPEG_INTERCHANGE_FORMAT);
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
        int intValue2 = exifAttribute2.getIntValue(this.mExifByteOrder);
        if (this.mMimeType == 7) {
            intValue += this.mOrfMakerNoteOffset;
        }
        if (intValue <= 0 || intValue2 <= 0) {
            return;
        }
        this.mHasThumbnail = true;
        if (this.mFilename == null && this.mAssetInputStream == null && this.mSeekableFileDescriptor == null) {
            byte[] bArr = new byte[intValue2];
            bVar.skip(intValue);
            bVar.read(bArr);
            this.mThumbnailBytes = bArr;
        }
        this.mThumbnailOffset = intValue;
        this.mThumbnailLength = intValue2;
    }

    private void handleThumbnailFromStrips(b bVar, HashMap map) {
        ExifAttribute exifAttribute = (ExifAttribute) map.get(TAG_STRIP_OFFSETS);
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get(TAG_STRIP_BYTE_COUNTS);
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        long[] jArrC = i.c(exifAttribute.getValue(this.mExifByteOrder));
        long[] jArrC2 = i.c(exifAttribute2.getValue(this.mExifByteOrder));
        if (jArrC == null || jArrC.length == 0 || jArrC2 == null || jArrC2.length == 0 || jArrC.length != jArrC2.length) {
            return;
        }
        long j16 = 0;
        for (long j17 : jArrC2) {
            j16 += j17;
        }
        int i16 = (int) j16;
        byte[] bArr = new byte[i16];
        this.mAreThumbnailStripsConsecutive = true;
        this.mHasThumbnailStrips = true;
        this.mHasThumbnail = true;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < jArrC.length; i19++) {
            int i26 = (int) jArrC[i19];
            int i27 = (int) jArrC2[i19];
            if (i19 < jArrC.length - 1 && i26 + i27 != jArrC[i19 + 1]) {
                this.mAreThumbnailStripsConsecutive = false;
            }
            int i28 = i26 - i17;
            if (i28 < 0) {
                return;
            }
            long j18 = i28;
            if (bVar.skip(j18) != j18) {
                return;
            }
            int i29 = i17 + i28;
            byte[] bArr2 = new byte[i27];
            if (bVar.read(bArr2) != i27) {
                return;
            }
            i17 = i29 + i27;
            System.arraycopy(bArr2, 0, bArr, i18, i27);
            i18 += i27;
        }
        this.mThumbnailBytes = bArr;
        if (this.mAreThumbnailStripsConsecutive) {
            this.mThumbnailOffset = (int) jArrC[0];
            this.mThumbnailLength = i16;
        }
    }

    private void initForFilename(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.mAssetInputStream = null;
        this.mFilename = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            if (isSeekableFD(fileInputStream.getFD())) {
                this.mSeekableFileDescriptor = fileInputStream.getFD();
            } else {
                this.mSeekableFileDescriptor = null;
            }
            loadAttributes(fileInputStream);
            i.b(fileInputStream);
        } catch (Throwable th7) {
            th = th7;
            fileInputStream2 = fileInputStream;
            i.b(fileInputStream2);
            throw th;
        }
    }

    private static boolean isExifDataOnly(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = IDENTIFIER_EXIF_APP1;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i16 = 0;
        while (true) {
            byte[] bArr3 = IDENTIFIER_EXIF_APP1;
            if (i16 >= bArr3.length) {
                return true;
            }
            if (bArr2[i16] != bArr3[i16]) {
                return false;
            }
            i16++;
        }
    }

    private boolean isHeifFormat(byte[] bArr) throws Throwable {
        b bVar;
        long length;
        byte[] bArr2;
        long j16;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
                try {
                    length = bVar.readInt();
                    bArr2 = new byte[4];
                    bVar.read(bArr2);
                } catch (Exception unused) {
                    bVar2 = bVar;
                    boolean z16 = DEBUG;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    return false;
                } catch (Throwable th6) {
                    th = th6;
                    bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception unused2) {
        }
        if (!Arrays.equals(bArr2, HEIF_TYPE_FTYP)) {
            bVar.close();
            return false;
        }
        if (length == 1) {
            length = bVar.readLong();
            j16 = 16;
            if (length < 16) {
                bVar.close();
                return false;
            }
        } else {
            j16 = 8;
        }
        if (length > bArr.length) {
            length = bArr.length;
        }
        long j17 = length - j16;
        if (j17 < 8) {
            bVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z17 = false;
        boolean z18 = false;
        for (long j18 = 0; j18 < j17 / 4; j18++) {
            if (bVar.read(bArr3) != 4) {
                bVar.close();
                return false;
            }
            if (j18 != 1) {
                if (Arrays.equals(bArr3, HEIF_BRAND_MIF1)) {
                    z17 = true;
                } else if (Arrays.equals(bArr3, HEIF_BRAND_HEIC)) {
                    z18 = true;
                }
                if (z17 && z18) {
                    bVar.close();
                    return true;
                }
            }
        }
        bVar.close();
        return false;
    }

    private static boolean isJpegFormat(byte[] bArr) {
        int i16 = 0;
        while (true) {
            byte[] bArr2 = JPEG_SIGNATURE;
            if (i16 >= bArr2.length) {
                return true;
            }
            if (bArr[i16] != bArr2[i16]) {
                return false;
            }
            i16++;
        }
    }

    private boolean isOrfFormat(byte[] bArr) throws Throwable {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            ByteOrder byteOrder = readByteOrder(bVar);
            this.mExifByteOrder = byteOrder;
            bVar.f6855e = byteOrder;
            short s16 = bVar.readShort();
            boolean z16 = s16 == 20306 || s16 == 21330;
            bVar.close();
            return z16;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th7) {
            th = th7;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    private boolean isPngFormat(byte[] bArr) {
        int i16 = 0;
        while (true) {
            byte[] bArr2 = PNG_SIGNATURE;
            if (i16 >= bArr2.length) {
                return true;
            }
            if (bArr[i16] != bArr2[i16]) {
                return false;
            }
            i16++;
        }
    }

    private boolean isRafFormat(byte[] bArr) {
        byte[] bytes = RAF_SIGNATURE.getBytes(Charset.defaultCharset());
        for (int i16 = 0; i16 < bytes.length; i16++) {
            if (bArr[i16] != bytes[i16]) {
                return false;
            }
        }
        return true;
    }

    private boolean isRw2Format(byte[] bArr) throws Throwable {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            ByteOrder byteOrder = readByteOrder(bVar);
            this.mExifByteOrder = byteOrder;
            bVar.f6855e = byteOrder;
            boolean z16 = bVar.readShort() == 85;
            bVar.close();
            return z16;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th7) {
            th = th7;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    private static boolean isSeekableFD(FileDescriptor fileDescriptor) {
        try {
            g.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isSupportedDataType(HashMap map) throws Throwable {
        ExifAttribute exifAttribute;
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get(TAG_BITS_PER_SAMPLE);
        if (exifAttribute2 == null) {
            return false;
        }
        int[] iArr = (int[]) exifAttribute2.getValue(this.mExifByteOrder);
        int[] iArr2 = BITS_PER_SAMPLE_RGB;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.mMimeType != 3 || (exifAttribute = (ExifAttribute) map.get(TAG_PHOTOMETRIC_INTERPRETATION)) == null) {
            return false;
        }
        int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
        return (intValue == 1 && Arrays.equals(iArr, BITS_PER_SAMPLE_GREYSCALE_2)) || (intValue == 6 && Arrays.equals(iArr, iArr2));
    }

    private static boolean isSupportedFormatForSavingAttributes(int i16) {
        return i16 == 4 || i16 == 13 || i16 == 14 || i16 == 3 || i16 == 0;
    }

    public static boolean isSupportedMimeType(String str) {
        if (str == null) {
            throw new NullPointerException("mimeType shouldn't be null");
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "image/x-fuji-raf":
            case "image/x-samsung-srw":
            case "image/x-sony-arw":
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/x-adobe-dng":
            case "image/x-panasonic-rw2":
            case "image/png":
            case "image/x-pentax-pef":
            case "image/x-olympus-orf":
            case "image/x-nikon-nef":
            case "image/x-nikon-nrw":
            case "image/x-canon-cr2":
                return true;
            default:
                return false;
        }
    }

    private boolean isThumbnail(HashMap map) {
        ExifAttribute exifAttribute = (ExifAttribute) map.get(TAG_IMAGE_LENGTH);
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get(TAG_IMAGE_WIDTH);
        if (exifAttribute == null || exifAttribute2 == null) {
            return false;
        }
        return exifAttribute.getIntValue(this.mExifByteOrder) <= 512 && exifAttribute2.getIntValue(this.mExifByteOrder) <= 512;
    }

    private boolean isWebpFormat(byte[] bArr) {
        int i16 = 0;
        while (true) {
            byte[] bArr2 = WEBP_SIGNATURE_1;
            if (i16 >= bArr2.length) {
                int i17 = 0;
                while (true) {
                    byte[] bArr3 = WEBP_SIGNATURE_2;
                    if (i17 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[WEBP_SIGNATURE_1.length + i17 + 4] != bArr3[i17]) {
                        return false;
                    }
                    i17++;
                }
            } else {
                if (bArr[i16] != bArr2[i16]) {
                    return false;
                }
                i16++;
            }
        }
    }

    private void loadAttributes(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i16 = 0; i16 < EXIF_TAGS.length; i16++) {
            try {
                try {
                    this.mAttributes[i16] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z16 = DEBUG;
                    addDefaultValuesForCompatibility();
                    if (!z16) {
                        return;
                    }
                }
            } finally {
                addDefaultValuesForCompatibility();
                if (DEBUG) {
                    printAttributes();
                }
            }
        }
        if (!this.mIsExifDataOnly) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.mMimeType = getMimeType(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (shouldSupportSeek(this.mMimeType)) {
            f fVar = new f(inputStream);
            if (this.mIsExifDataOnly) {
                getStandaloneAttributes(fVar);
            } else {
                int i17 = this.mMimeType;
                if (i17 == 12) {
                    getHeifAttributes(fVar);
                } else if (i17 == 7) {
                    getOrfAttributes(fVar);
                } else if (i17 == 10) {
                    getRw2Attributes(fVar);
                } else {
                    getRawAttributes(fVar);
                }
            }
            fVar.b(this.mOffsetToExifData);
            setThumbnailData(fVar);
        } else {
            b bVar = new b(inputStream);
            int i18 = this.mMimeType;
            if (i18 == 4) {
                getJpegAttributes(bVar, 0, 0);
            } else if (i18 == 13) {
                getPngAttributes(bVar);
            } else if (i18 == 9) {
                getRafAttributes(bVar);
            } else if (i18 == 14) {
                getWebpAttributes(bVar);
            }
        }
    }

    private static Long parseDateTime(String str, String str2, String str3) throws NumberFormatException {
        long j16;
        if (str != null && NON_ZERO_TIME_PATTERN.matcher(str).matches()) {
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Date date = sFormatterPrimary.parse(str, parsePosition);
                if (date == null && (date = sFormatterSecondary.parse(str, parsePosition)) == null) {
                    return null;
                }
                long time = date.getTime();
                if (str3 != null) {
                    String strSubstring = str3.substring(0, 1);
                    int i16 = Integer.parseInt(str3.substring(1, 3));
                    int i17 = Integer.parseInt(str3.substring(4, 6));
                    if (("+".equals(strSubstring) || "-".equals(strSubstring)) && ":".equals(str3.substring(3, 4)) && i16 <= 14) {
                        time += ((i16 * 60) + i17) * 60 * 1000 * ("-".equals(strSubstring) ? 1 : -1);
                    }
                }
                if (str2 != null) {
                    try {
                        int iMin = Math.min(str2.length(), 3);
                        j16 = Long.parseLong(str2.substring(0, iMin));
                        while (iMin < 3) {
                            j16 *= 10;
                            iMin++;
                        }
                    } catch (NumberFormatException unused) {
                        j16 = 0;
                    }
                    time += j16;
                }
                return Long.valueOf(time);
            } catch (IllegalArgumentException unused2) {
            }
        }
        return null;
    }

    private void parseTiffHeaders(b bVar) throws IOException {
        ByteOrder byteOrder = readByteOrder(bVar);
        this.mExifByteOrder = byteOrder;
        bVar.f6855e = byteOrder;
        int unsignedShort = bVar.readUnsignedShort();
        int i16 = this.mMimeType;
        if (i16 != 7 && i16 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i17 = bVar.readInt();
        if (i17 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i17);
        }
        int i18 = i17 - 8;
        if (i18 > 0) {
            bVar.a(i18);
        }
    }

    private void printAttributes() throws Throwable {
        int i16 = 0;
        while (true) {
            HashMap<String, ExifAttribute>[] mapArr = this.mAttributes;
            if (i16 >= mapArr.length) {
                return;
            }
            mapArr[i16].size();
            for (Map.Entry<String, ExifAttribute> entry : this.mAttributes[i16].entrySet()) {
                ExifAttribute value = entry.getValue();
                entry.getKey();
                value.toString();
                value.getStringValue(this.mExifByteOrder);
            }
            i16++;
        }
    }

    private ByteOrder readByteOrder(b bVar) throws IOException {
        short s16 = bVar.readShort();
        if (s16 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s16 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s16));
    }

    private void readExifSegment(byte[] bArr, int i16) throws IOException {
        f fVar = new f(bArr);
        parseTiffHeaders(fVar);
        readImageFileDirectory(fVar, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void readImageFileDirectory(androidx.exifinterface.media.f r27, int r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.readImageFileDirectory(androidx.exifinterface.media.f, int):void");
    }

    private void removeAttribute(String str) {
        for (int i16 = 0; i16 < EXIF_TAGS.length; i16++) {
            this.mAttributes[i16].remove(str);
        }
    }

    private void replaceInvalidTags(int i16, String str, String str2) {
        if (this.mAttributes[i16].isEmpty() || this.mAttributes[i16].get(str) == null) {
            return;
        }
        HashMap<String, ExifAttribute> map = this.mAttributes[i16];
        map.put(str2, map.get(str));
        this.mAttributes[i16].remove(str);
    }

    private void retrieveJpegImageSize(f fVar, int i16) throws Throwable {
        ExifAttribute exifAttribute = this.mAttributes[i16].get(TAG_IMAGE_LENGTH);
        ExifAttribute exifAttribute2 = this.mAttributes[i16].get(TAG_IMAGE_WIDTH);
        if (exifAttribute == null || exifAttribute2 == null) {
            ExifAttribute exifAttribute3 = this.mAttributes[i16].get(TAG_JPEG_INTERCHANGE_FORMAT);
            ExifAttribute exifAttribute4 = this.mAttributes[i16].get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            if (exifAttribute3 == null || exifAttribute4 == null) {
                return;
            }
            int intValue = exifAttribute3.getIntValue(this.mExifByteOrder);
            int intValue2 = exifAttribute3.getIntValue(this.mExifByteOrder);
            fVar.b(intValue);
            byte[] bArr = new byte[intValue2];
            fVar.read(bArr);
            getJpegAttributes(new b(bArr), intValue, i16);
        }
    }

    private void saveJpegAttributes(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (DEBUG) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-40);
        ExifAttribute exifAttributeRemove = (getAttribute(TAG_XMP) == null || !this.mXmpIsFromSeparateMarker) ? null : this.mAttributes[0].remove(TAG_XMP);
        cVar.a(-1);
        cVar.a(-31);
        writeExifSegment(cVar);
        if (exifAttributeRemove != null) {
            this.mAttributes[0].put(TAG_XMP, exifAttributeRemove);
        }
        byte[] bArr = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b16 = bVar.readByte();
            if (b16 == -39 || b16 == -38) {
                cVar.a(-1);
                cVar.a(b16);
                i.d(bVar, cVar);
                return;
            }
            if (b16 != -31) {
                cVar.a(-1);
                cVar.a(b16);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.c((short) unsignedShort);
                int i16 = unsignedShort - 2;
                if (i16 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i16 > 0) {
                    int i17 = bVar.read(bArr, 0, Math.min(i16, 4096));
                    if (i17 >= 0) {
                        cVar.write(bArr, 0, i17);
                        i16 -= i17;
                    }
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort() - 2;
                if (unsignedShort2 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (unsignedShort2 >= 6) {
                    if (bVar.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, IDENTIFIER_EXIF_APP1)) {
                        bVar.a(unsignedShort2 - 6);
                    }
                }
                cVar.a(-1);
                cVar.a(b16);
                cVar.c((short) (unsignedShort2 + 2));
                if (unsignedShort2 >= 6) {
                    unsignedShort2 -= 6;
                    cVar.write(bArr2);
                }
                while (unsignedShort2 > 0) {
                    int i18 = bVar.read(bArr, 0, Math.min(unsignedShort2, 4096));
                    if (i18 >= 0) {
                        cVar.write(bArr, 0, i18);
                        unsignedShort2 -= i18;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void savePngAttributes(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        if (DEBUG) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        b bVar = new b(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = PNG_SIGNATURE;
        i.e(bVar, cVar, bArr.length);
        int i16 = this.mOffsetToExifData;
        if (i16 == 0) {
            int i17 = bVar.readInt();
            cVar.b(i17);
            i.e(bVar, cVar, i17 + 4 + 4);
        } else {
            i.e(bVar, cVar, ((i16 - bArr.length) - 4) - 4);
            bVar.a(bVar.readInt() + 4 + 4);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            c cVar2 = new c(byteArrayOutputStream, byteOrder);
            writeExifSegment(cVar2);
            byte[] byteArray = ((ByteArrayOutputStream) cVar2.f6858d).toByteArray();
            cVar.write(byteArray);
            CRC32 crc32 = new CRC32();
            crc32.update(byteArray, 4, byteArray.length - 4);
            cVar.b((int) crc32.getValue());
            i.b(byteArrayOutputStream);
            i.d(bVar, cVar);
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream2 = byteArrayOutputStream;
            i.b(byteArrayOutputStream2);
            throw th;
        }
    }

    private void saveWebpAttributes(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i16;
        int i17;
        int i18;
        int i19;
        if (DEBUG) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = WEBP_SIGNATURE_1;
        i.e(bVar, cVar, bArr.length);
        byte[] bArr2 = WEBP_SIGNATURE_2;
        bVar.a(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i26 = this.mOffsetToExifData;
                    if (i26 != 0) {
                        i.e(bVar, cVar2, ((i26 - ((bArr.length + 4) + bArr2.length)) - 4) - 4);
                        bVar.a(4);
                        bVar.a(bVar.readInt());
                        writeExifSegment(cVar2);
                    } else {
                        byte[] bArr3 = new byte[4];
                        if (bVar.read(bArr3) != 4) {
                            throw new IOException("Encountered invalid length while parsing WebP chunk type");
                        }
                        byte[] bArr4 = WEBP_CHUNK_TYPE_VP8X;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i27 = bVar.readInt();
                            byte[] bArr5 = new byte[i27 % 2 == 1 ? i27 + 1 : i27];
                            bVar.read(bArr5);
                            byte b16 = (byte) (8 | bArr5[0]);
                            bArr5[0] = b16;
                            boolean z16 = ((b16 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.b(i27);
                            cVar2.write(bArr5);
                            if (z16) {
                                copyChunksUpToGivenChunkType(bVar, cVar2, WEBP_CHUNK_TYPE_ANIM, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    inputStream.read(bArr6);
                                    if (!Arrays.equals(bArr6, WEBP_CHUNK_TYPE_ANMF)) {
                                        break;
                                    } else {
                                        copyWebPChunk(bVar, cVar2, bArr6);
                                    }
                                }
                                writeExifSegment(cVar2);
                            } else {
                                copyChunksUpToGivenChunkType(bVar, cVar2, WEBP_CHUNK_TYPE_VP8, WEBP_CHUNK_TYPE_VP8L);
                                writeExifSegment(cVar2);
                            }
                        } else {
                            byte[] bArr7 = WEBP_CHUNK_TYPE_VP8;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, WEBP_CHUNK_TYPE_VP8L)) {
                                int i28 = bVar.readInt();
                                int i29 = i28 % 2 == 1 ? i28 + 1 : i28;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    bVar.read(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    if (bVar.read(bArr9) != 3 || !Arrays.equals(WEBP_VP8_SIGNATURE, bArr9)) {
                                        throw new IOException("Encountered error while checking VP8 signature");
                                    }
                                    i16 = bVar.readInt();
                                    i17 = (i16 << 18) >> 18;
                                    i18 = (i16 << 2) >> 18;
                                    i29 -= 10;
                                    i19 = 0;
                                } else if (!Arrays.equals(bArr3, WEBP_CHUNK_TYPE_VP8L)) {
                                    i16 = 0;
                                    i17 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                } else {
                                    if (bVar.readByte() != 47) {
                                        throw new IOException("Encountered error while checking VP8L signature");
                                    }
                                    i16 = bVar.readInt();
                                    i19 = i16 & 8;
                                    i29 -= 5;
                                    i18 = ((i16 << 4) >> 18) + 1;
                                    i17 = ((i16 << 18) >> 18) + 1;
                                }
                                cVar2.write(bArr4);
                                cVar2.b(10);
                                byte[] bArr10 = new byte[10];
                                byte b17 = (byte) (bArr10[0] | 8);
                                bArr10[0] = b17;
                                bArr10[0] = (byte) (b17 | (i19 << 4));
                                int i36 = i17 - 1;
                                int i37 = i18 - 1;
                                bArr10[4] = (byte) i36;
                                bArr10[5] = (byte) (i36 >> 8);
                                bArr10[6] = (byte) (i36 >> 16);
                                bArr10[7] = (byte) i37;
                                bArr10[8] = (byte) (i37 >> 8);
                                bArr10[9] = (byte) (i37 >> 16);
                                cVar2.write(bArr10);
                                cVar2.write(bArr3);
                                cVar2.b(i28);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(WEBP_VP8_SIGNATURE);
                                    cVar2.b(i16);
                                } else if (Arrays.equals(bArr3, WEBP_CHUNK_TYPE_VP8L)) {
                                    cVar2.write(47);
                                    cVar2.b(i16);
                                }
                                i.e(bVar, cVar2, i29);
                                writeExifSegment(cVar2);
                            }
                        }
                    }
                    i.d(bVar, cVar2);
                    int size = byteArrayOutputStream2.size();
                    byte[] bArr11 = WEBP_SIGNATURE_2;
                    cVar.b(size + bArr11.length);
                    cVar.write(bArr11);
                    byteArrayOutputStream2.writeTo(cVar);
                    i.b(byteArrayOutputStream2);
                } catch (Exception e16) {
                    e = e16;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th6) {
                    th = th6;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    i.b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    private void setThumbnailData(b bVar) throws Throwable {
        HashMap<String, ExifAttribute> map = this.mAttributes[4];
        ExifAttribute exifAttribute = map.get(TAG_COMPRESSION);
        if (exifAttribute == null) {
            this.mThumbnailCompression = 6;
            handleThumbnailFromJfif(bVar, map);
            return;
        }
        int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
        this.mThumbnailCompression = intValue;
        if (intValue != 1) {
            if (intValue == 6) {
                handleThumbnailFromJfif(bVar, map);
                return;
            } else if (intValue != 7) {
                return;
            }
        }
        if (isSupportedDataType(map)) {
            handleThumbnailFromStrips(bVar, map);
        }
    }

    private static boolean shouldSupportSeek(int i16) {
        return (i16 == 4 || i16 == 9 || i16 == 13 || i16 == 14) ? false : true;
    }

    private void swapBasedOnImageSize(int i16, int i17) throws Throwable {
        if (this.mAttributes[i16].isEmpty() || this.mAttributes[i17].isEmpty()) {
            return;
        }
        ExifAttribute exifAttribute = this.mAttributes[i16].get(TAG_IMAGE_LENGTH);
        ExifAttribute exifAttribute2 = this.mAttributes[i16].get(TAG_IMAGE_WIDTH);
        ExifAttribute exifAttribute3 = this.mAttributes[i17].get(TAG_IMAGE_LENGTH);
        ExifAttribute exifAttribute4 = this.mAttributes[i17].get(TAG_IMAGE_WIDTH);
        if (exifAttribute == null || exifAttribute2 == null || exifAttribute3 == null || exifAttribute4 == null) {
            return;
        }
        int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
        int intValue2 = exifAttribute2.getIntValue(this.mExifByteOrder);
        int intValue3 = exifAttribute3.getIntValue(this.mExifByteOrder);
        int intValue4 = exifAttribute4.getIntValue(this.mExifByteOrder);
        if (intValue >= intValue3 || intValue2 >= intValue4) {
            return;
        }
        HashMap<String, ExifAttribute>[] mapArr = this.mAttributes;
        HashMap<String, ExifAttribute> map = mapArr[i16];
        mapArr[i16] = mapArr[i17];
        mapArr[i17] = map;
    }

    private void updateImageSizeValues(f fVar, int i16) throws Throwable {
        ExifAttribute exifAttributeCreateUShort;
        ExifAttribute exifAttributeCreateUShort2;
        ExifAttribute exifAttribute = this.mAttributes[i16].get(TAG_DEFAULT_CROP_SIZE);
        ExifAttribute exifAttribute2 = this.mAttributes[i16].get(TAG_RW2_SENSOR_TOP_BORDER);
        ExifAttribute exifAttribute3 = this.mAttributes[i16].get(TAG_RW2_SENSOR_LEFT_BORDER);
        ExifAttribute exifAttribute4 = this.mAttributes[i16].get(TAG_RW2_SENSOR_BOTTOM_BORDER);
        ExifAttribute exifAttribute5 = this.mAttributes[i16].get(TAG_RW2_SENSOR_RIGHT_BORDER);
        if (exifAttribute != null) {
            if (exifAttribute.format == 5) {
                e[] eVarArr = (e[]) exifAttribute.getValue(this.mExifByteOrder);
                if (eVarArr == null || eVarArr.length != 2) {
                    Arrays.toString(eVarArr);
                    return;
                } else {
                    exifAttributeCreateUShort = ExifAttribute.createURational(eVarArr[0], this.mExifByteOrder);
                    exifAttributeCreateUShort2 = ExifAttribute.createURational(eVarArr[1], this.mExifByteOrder);
                }
            } else {
                int[] iArr = (int[]) exifAttribute.getValue(this.mExifByteOrder);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    exifAttributeCreateUShort = ExifAttribute.createUShort(iArr[0], this.mExifByteOrder);
                    exifAttributeCreateUShort2 = ExifAttribute.createUShort(iArr[1], this.mExifByteOrder);
                }
            }
            this.mAttributes[i16].put(TAG_IMAGE_WIDTH, exifAttributeCreateUShort);
            this.mAttributes[i16].put(TAG_IMAGE_LENGTH, exifAttributeCreateUShort2);
            return;
        }
        if (exifAttribute2 == null || exifAttribute3 == null || exifAttribute4 == null || exifAttribute5 == null) {
            retrieveJpegImageSize(fVar, i16);
            return;
        }
        int intValue = exifAttribute2.getIntValue(this.mExifByteOrder);
        int intValue2 = exifAttribute4.getIntValue(this.mExifByteOrder);
        int intValue3 = exifAttribute5.getIntValue(this.mExifByteOrder);
        int intValue4 = exifAttribute3.getIntValue(this.mExifByteOrder);
        if (intValue2 <= intValue || intValue3 <= intValue4) {
            return;
        }
        ExifAttribute exifAttributeCreateUShort3 = ExifAttribute.createUShort(intValue2 - intValue, this.mExifByteOrder);
        ExifAttribute exifAttributeCreateUShort4 = ExifAttribute.createUShort(intValue3 - intValue4, this.mExifByteOrder);
        this.mAttributes[i16].put(TAG_IMAGE_LENGTH, exifAttributeCreateUShort3);
        this.mAttributes[i16].put(TAG_IMAGE_WIDTH, exifAttributeCreateUShort4);
    }

    private void validateImages() throws Throwable {
        swapBasedOnImageSize(0, 5);
        swapBasedOnImageSize(0, 4);
        swapBasedOnImageSize(5, 4);
        ExifAttribute exifAttribute = this.mAttributes[1].get(TAG_PIXEL_X_DIMENSION);
        ExifAttribute exifAttribute2 = this.mAttributes[1].get(TAG_PIXEL_Y_DIMENSION);
        if (exifAttribute != null && exifAttribute2 != null) {
            this.mAttributes[0].put(TAG_IMAGE_WIDTH, exifAttribute);
            this.mAttributes[0].put(TAG_IMAGE_LENGTH, exifAttribute2);
        }
        if (this.mAttributes[4].isEmpty() && isThumbnail(this.mAttributes[5])) {
            HashMap<String, ExifAttribute>[] mapArr = this.mAttributes;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        isThumbnail(this.mAttributes[4]);
        replaceInvalidTags(0, TAG_THUMBNAIL_ORIENTATION, TAG_ORIENTATION);
        replaceInvalidTags(0, TAG_THUMBNAIL_IMAGE_LENGTH, TAG_IMAGE_LENGTH);
        replaceInvalidTags(0, TAG_THUMBNAIL_IMAGE_WIDTH, TAG_IMAGE_WIDTH);
        replaceInvalidTags(5, TAG_THUMBNAIL_ORIENTATION, TAG_ORIENTATION);
        replaceInvalidTags(5, TAG_THUMBNAIL_IMAGE_LENGTH, TAG_IMAGE_LENGTH);
        replaceInvalidTags(5, TAG_THUMBNAIL_IMAGE_WIDTH, TAG_IMAGE_WIDTH);
        replaceInvalidTags(4, TAG_ORIENTATION, TAG_THUMBNAIL_ORIENTATION);
        replaceInvalidTags(4, TAG_IMAGE_LENGTH, TAG_THUMBNAIL_IMAGE_LENGTH);
        replaceInvalidTags(4, TAG_IMAGE_WIDTH, TAG_THUMBNAIL_IMAGE_WIDTH);
    }

    private int writeExifSegment(c cVar) throws IOException {
        d[][] dVarArr = EXIF_TAGS;
        int[] iArr = new int[dVarArr.length];
        int[] iArr2 = new int[dVarArr.length];
        for (d dVar : EXIF_POINTER_TAGS) {
            removeAttribute(dVar.f6861b);
        }
        if (this.mHasThumbnail) {
            if (this.mHasThumbnailStrips) {
                removeAttribute(TAG_STRIP_OFFSETS);
                removeAttribute(TAG_STRIP_BYTE_COUNTS);
            } else {
                removeAttribute(TAG_JPEG_INTERCHANGE_FORMAT);
                removeAttribute(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            }
        }
        for (int i16 = 0; i16 < EXIF_TAGS.length; i16++) {
            for (Object obj : this.mAttributes[i16].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.mAttributes[i16].remove(entry.getKey());
                }
            }
        }
        if (!this.mAttributes[1].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[1].f6861b, ExifAttribute.createULong(0L, this.mExifByteOrder));
        }
        if (!this.mAttributes[2].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[2].f6861b, ExifAttribute.createULong(0L, this.mExifByteOrder));
        }
        if (!this.mAttributes[3].isEmpty()) {
            this.mAttributes[1].put(EXIF_POINTER_TAGS[3].f6861b, ExifAttribute.createULong(0L, this.mExifByteOrder));
        }
        if (this.mHasThumbnail) {
            if (this.mHasThumbnailStrips) {
                this.mAttributes[4].put(TAG_STRIP_OFFSETS, ExifAttribute.createUShort(0, this.mExifByteOrder));
                this.mAttributes[4].put(TAG_STRIP_BYTE_COUNTS, ExifAttribute.createUShort(this.mThumbnailLength, this.mExifByteOrder));
            } else {
                this.mAttributes[4].put(TAG_JPEG_INTERCHANGE_FORMAT, ExifAttribute.createULong(0L, this.mExifByteOrder));
                this.mAttributes[4].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ExifAttribute.createULong(this.mThumbnailLength, this.mExifByteOrder));
            }
        }
        for (int i17 = 0; i17 < EXIF_TAGS.length; i17++) {
            Iterator<Map.Entry<String, ExifAttribute>> it = this.mAttributes[i17].entrySet().iterator();
            int i18 = 0;
            while (it.hasNext()) {
                int size = it.next().getValue().size();
                if (size > 4) {
                    i18 += size;
                }
            }
            iArr2[i17] = iArr2[i17] + i18;
        }
        int size2 = 8;
        for (int i19 = 0; i19 < EXIF_TAGS.length; i19++) {
            if (!this.mAttributes[i19].isEmpty()) {
                iArr[i19] = size2;
                size2 += (this.mAttributes[i19].size() * 12) + 2 + 4 + iArr2[i19];
            }
        }
        if (this.mHasThumbnail) {
            if (this.mHasThumbnailStrips) {
                this.mAttributes[4].put(TAG_STRIP_OFFSETS, ExifAttribute.createUShort(size2, this.mExifByteOrder));
            } else {
                this.mAttributes[4].put(TAG_JPEG_INTERCHANGE_FORMAT, ExifAttribute.createULong(size2, this.mExifByteOrder));
            }
            this.mThumbnailOffset = size2;
            size2 += this.mThumbnailLength;
        }
        if (this.mMimeType == 4) {
            size2 += 8;
        }
        if (DEBUG) {
            for (int i26 = 0; i26 < EXIF_TAGS.length; i26++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i26), Integer.valueOf(iArr[i26]), Integer.valueOf(this.mAttributes[i26].size()), Integer.valueOf(iArr2[i26]), Integer.valueOf(size2));
            }
        }
        if (!this.mAttributes[1].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[1].f6861b, ExifAttribute.createULong(iArr[1], this.mExifByteOrder));
        }
        if (!this.mAttributes[2].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[2].f6861b, ExifAttribute.createULong(iArr[2], this.mExifByteOrder));
        }
        if (!this.mAttributes[3].isEmpty()) {
            this.mAttributes[1].put(EXIF_POINTER_TAGS[3].f6861b, ExifAttribute.createULong(iArr[3], this.mExifByteOrder));
        }
        int i27 = this.mMimeType;
        if (i27 == 4) {
            cVar.c((short) size2);
            cVar.write(IDENTIFIER_EXIF_APP1);
        } else if (i27 == 13) {
            cVar.b(size2);
            cVar.write(PNG_CHUNK_TYPE_EXIF);
        } else if (i27 == 14) {
            cVar.write(WEBP_CHUNK_TYPE_EXIF);
            cVar.b(size2);
        }
        cVar.c(this.mExifByteOrder == ByteOrder.BIG_ENDIAN ? BYTE_ALIGN_MM : BYTE_ALIGN_II);
        cVar.f6859e = this.mExifByteOrder;
        cVar.c((short) 42);
        cVar.b((int) 8);
        for (int i28 = 0; i28 < EXIF_TAGS.length; i28++) {
            if (!this.mAttributes[i28].isEmpty()) {
                cVar.c((short) this.mAttributes[i28].size());
                int size3 = iArr[i28] + 2 + (this.mAttributes[i28].size() * 12) + 4;
                for (Map.Entry<String, ExifAttribute> entry2 : this.mAttributes[i28].entrySet()) {
                    int i29 = sExifTagMapsForWriting[i28].get(entry2.getKey()).f6860a;
                    ExifAttribute value = entry2.getValue();
                    int size4 = value.size();
                    cVar.c((short) i29);
                    cVar.c((short) value.format);
                    cVar.b(value.numberOfComponents);
                    if (size4 > 4) {
                        cVar.b(size3);
                        size3 += size4;
                    } else {
                        cVar.write(value.bytes);
                        if (size4 < 4) {
                            while (size4 < 4) {
                                cVar.a(0);
                                size4++;
                            }
                        }
                    }
                }
                if (i28 != 0 || this.mAttributes[4].isEmpty()) {
                    cVar.b((int) 0);
                } else {
                    cVar.b(iArr[4]);
                }
                Iterator<Map.Entry<String, ExifAttribute>> it5 = this.mAttributes[i28].entrySet().iterator();
                while (it5.hasNext()) {
                    byte[] bArr = it5.next().getValue().bytes;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.mHasThumbnail) {
            cVar.write(getThumbnailBytes());
        }
        if (this.mMimeType == 14 && size2 % 2 == 1) {
            cVar.a(0);
        }
        cVar.f6859e = ByteOrder.BIG_ENDIAN;
        return size2;
    }

    public void flipHorizontally() {
        int i16 = 1;
        switch (getAttributeInt(TAG_ORIENTATION, 1)) {
            case 1:
                i16 = 2;
                break;
            case 2:
                break;
            case 3:
                i16 = 4;
                break;
            case 4:
                i16 = 3;
                break;
            case 5:
                i16 = 6;
                break;
            case 6:
                i16 = 5;
                break;
            case 7:
                i16 = 8;
                break;
            case 8:
                i16 = 7;
                break;
            default:
                i16 = 0;
                break;
        }
        setAttribute(TAG_ORIENTATION, Integer.toString(i16));
    }

    public void flipVertically() {
        int i16 = 1;
        switch (getAttributeInt(TAG_ORIENTATION, 1)) {
            case 1:
                i16 = 4;
                break;
            case 2:
                i16 = 3;
                break;
            case 3:
                i16 = 2;
                break;
            case 4:
                break;
            case 5:
                i16 = 8;
                break;
            case 6:
                i16 = 7;
                break;
            case 7:
                i16 = 6;
                break;
            case 8:
                i16 = 5;
                break;
            default:
                i16 = 0;
                break;
        }
        setAttribute(TAG_ORIENTATION, Integer.toString(i16));
    }

    public double getAltitude(double d16) {
        double attributeDouble = getAttributeDouble(TAG_GPS_ALTITUDE, -1.0d);
        int attributeInt = getAttributeInt(TAG_GPS_ALTITUDE_REF, -1);
        if (attributeDouble < 0.0d || attributeInt < 0) {
            return d16;
        }
        return attributeDouble * (attributeInt != 1 ? 1 : -1);
    }

    public String getAttribute(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttribute = getExifAttribute(str);
        if (exifAttribute != null) {
            if (!sTagSetForCompatibility.contains(str)) {
                return exifAttribute.getStringValue(this.mExifByteOrder);
            }
            if (str.equals(TAG_GPS_TIMESTAMP)) {
                int i16 = exifAttribute.format;
                if (i16 != 5 && i16 != 10) {
                    return null;
                }
                e[] eVarArr = (e[]) exifAttribute.getValue(this.mExifByteOrder);
                if (eVarArr == null || eVarArr.length != 3) {
                    Arrays.toString(eVarArr);
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f6864a / eVar.f6865b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f6864a / eVar2.f6865b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f6864a / eVar3.f6865b)));
            }
            try {
                return Double.toString(exifAttribute.getDoubleValue(this.mExifByteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public byte[] getAttributeBytes(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttribute = getExifAttribute(str);
        if (exifAttribute != null) {
            return exifAttribute.bytes;
        }
        return null;
    }

    public double getAttributeDouble(String str, double d16) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttribute = getExifAttribute(str);
        if (exifAttribute == null) {
            return d16;
        }
        try {
            return exifAttribute.getDoubleValue(this.mExifByteOrder);
        } catch (NumberFormatException unused) {
            return d16;
        }
    }

    public int getAttributeInt(String str, int i16) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttribute = getExifAttribute(str);
        if (exifAttribute == null) {
            return i16;
        }
        try {
            return exifAttribute.getIntValue(this.mExifByteOrder);
        } catch (NumberFormatException unused) {
            return i16;
        }
    }

    public long[] getAttributeRange(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (this.mModified) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        ExifAttribute exifAttribute = getExifAttribute(str);
        if (exifAttribute != null) {
            return new long[]{exifAttribute.bytesOffset, exifAttribute.bytes.length};
        }
        return null;
    }

    public Long getDateTime() {
        return parseDateTime(getAttribute(TAG_DATETIME), getAttribute(TAG_SUBSEC_TIME), getAttribute(TAG_OFFSET_TIME));
    }

    public Long getDateTimeDigitized() {
        return parseDateTime(getAttribute(TAG_DATETIME_DIGITIZED), getAttribute(TAG_SUBSEC_TIME_DIGITIZED), getAttribute(TAG_OFFSET_TIME_DIGITIZED));
    }

    public Long getDateTimeOriginal() {
        return parseDateTime(getAttribute(TAG_DATETIME_ORIGINAL), getAttribute(TAG_SUBSEC_TIME_ORIGINAL), getAttribute(TAG_OFFSET_TIME_ORIGINAL));
    }

    public Long getGpsDateTime() {
        String attribute = getAttribute(TAG_GPS_DATESTAMP);
        String attribute2 = getAttribute(TAG_GPS_TIMESTAMP);
        if (attribute != null && attribute2 != null) {
            Pattern pattern = NON_ZERO_TIME_PATTERN;
            if (pattern.matcher(attribute).matches() || pattern.matcher(attribute2).matches()) {
                String str = attribute + ' ' + attribute2;
                ParsePosition parsePosition = new ParsePosition(0);
                try {
                    Date date = sFormatterPrimary.parse(str, parsePosition);
                    if (date == null && (date = sFormatterSecondary.parse(str, parsePosition)) == null) {
                        return null;
                    }
                    return Long.valueOf(date.getTime());
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return null;
    }

    @Deprecated
    public boolean getLatLong(float[] fArr) {
        double[] latLong = getLatLong();
        if (latLong == null) {
            return false;
        }
        fArr[0] = (float) latLong[0];
        fArr[1] = (float) latLong[1];
        return true;
    }

    public int getRotationDegrees() {
        switch (getAttributeInt(TAG_ORIENTATION, 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public byte[] getThumbnail() {
        int i16 = this.mThumbnailCompression;
        if (i16 == 6 || i16 == 7) {
            return getThumbnailBytes();
        }
        return null;
    }

    public Bitmap getThumbnailBitmap() throws Throwable {
        if (!this.mHasThumbnail) {
            return null;
        }
        if (this.mThumbnailBytes == null) {
            this.mThumbnailBytes = getThumbnailBytes();
        }
        int i16 = this.mThumbnailCompression;
        if (i16 == 6 || i16 == 7) {
            byte[] bArr = this.mThumbnailBytes;
            int i17 = this.mThumbnailLength;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(0);
            arrayList.add(bArr);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "androidx/exifinterface/media/ExifInterface", "getThumbnailBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "androidx/exifinterface/media/ExifInterface", "getThumbnailBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            return bitmapDecodeByteArray;
        }
        if (i16 != 1) {
            return null;
        }
        int length = this.mThumbnailBytes.length / 3;
        int[] iArr = new int[length];
        for (int i18 = 0; i18 < length; i18++) {
            byte[] bArr2 = this.mThumbnailBytes;
            int i19 = i18 * 3;
            iArr[i18] = (bArr2[i19] << v2encoder.enumCODEC_vcodec2) + 0 + (bArr2[i19 + 1] << 8) + bArr2[i19 + 2];
        }
        ExifAttribute exifAttribute = this.mAttributes[4].get(TAG_THUMBNAIL_IMAGE_LENGTH);
        ExifAttribute exifAttribute2 = this.mAttributes[4].get(TAG_THUMBNAIL_IMAGE_WIDTH);
        if (exifAttribute == null || exifAttribute2 == null) {
            return null;
        }
        int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
        int intValue2 = exifAttribute2.getIntValue(this.mExifByteOrder);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config);
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(intValue));
        arrayList2.add(Integer.valueOf(intValue2));
        arrayList2.add(iArr);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "androidx/exifinterface/media/ExifInterface", "getThumbnailBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int[]) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), (Bitmap.Config) arrayList2.get(3));
        ie0.a.e(obj2, bitmapCreateBitmap, "androidx/exifinterface/media/ExifInterface", "getThumbnailBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] getThumbnailBytes() throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r8.mHasThumbnail
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            byte[] r0 = r8.mThumbnailBytes
            if (r0 == 0) goto Lb
            return r0
        Lb:
            android.content.res.AssetManager$AssetInputStream r0 = r8.mAssetInputStream     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L9a
            if (r0 == 0) goto L28
            boolean r2 = r0.markSupported()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L25
            if (r2 == 0) goto L1a
            r0.reset()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L25
        L18:
            r2 = r1
            goto L49
        L1a:
            androidx.exifinterface.media.i.b(r0)
            return r1
        L1e:
            r2 = move-exception
            r7 = r1
            r1 = r0
            r0 = r2
            r2 = r7
            goto L91
        L25:
            r2 = r1
            goto L9c
        L28:
            java.lang.String r0 = r8.mFilename     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L9a
            if (r0 == 0) goto L34
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L9a
            java.lang.String r2 = r8.mFilename     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L9a
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L9a
            goto L18
        L34:
            java.io.FileDescriptor r0 = r8.mSeekableFileDescriptor     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L9a
            java.io.FileDescriptor r0 = androidx.exifinterface.media.g.b(r0)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L9a
            int r2 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L8b
            r3 = 0
            androidx.exifinterface.media.g.c(r0, r3, r2)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L8b
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L8b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L8b
            r7 = r2
            r2 = r0
            r0 = r7
        L49:
            int r3 = r8.mThumbnailOffset     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            int r4 = r8.mOffsetToExifData     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            int r3 = r3 + r4
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            long r3 = r0.skip(r3)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            int r5 = r8.mThumbnailOffset     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            int r6 = r8.mOffsetToExifData     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            int r5 = r5 + r6
            long r5 = (long) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            java.lang.String r4 = "Corrupted image"
            if (r3 != 0) goto L7c
            int r3 = r8.mThumbnailLength     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            int r5 = r0.read(r3)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            int r6 = r8.mThumbnailLength     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            if (r5 != r6) goto L76
            r8.mThumbnailBytes = r3     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            androidx.exifinterface.media.i.b(r0)
            if (r2 == 0) goto L75
            androidx.exifinterface.media.g.a(r2)     // Catch: java.lang.Exception -> L75
        L75:
            return r3
        L76:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            throw r3     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
        L7c:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
            throw r3     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L9c
        L82:
            r1 = move-exception
            r7 = r1
            r1 = r0
        L85:
            r0 = r7
            goto L91
        L87:
            r2 = move-exception
            r7 = r2
            r2 = r0
            goto L85
        L8b:
            r2 = r0
            r0 = r1
            goto L9c
        L8e:
            r2 = move-exception
            r0 = r2
            r2 = r1
        L91:
            androidx.exifinterface.media.i.b(r1)
            if (r2 == 0) goto L99
            androidx.exifinterface.media.g.a(r2)     // Catch: java.lang.Exception -> L99
        L99:
            throw r0
        L9a:
            r0 = r1
            r2 = r0
        L9c:
            androidx.exifinterface.media.i.b(r0)
            if (r2 == 0) goto La4
            androidx.exifinterface.media.g.a(r2)     // Catch: java.lang.Exception -> La4
        La4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getThumbnailBytes():byte[]");
    }

    public long[] getThumbnailRange() {
        if (this.mModified) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        if (!this.mHasThumbnail) {
            return null;
        }
        if (!this.mHasThumbnailStrips || this.mAreThumbnailStripsConsecutive) {
            return new long[]{this.mThumbnailOffset + this.mOffsetToExifData, this.mThumbnailLength};
        }
        return null;
    }

    public boolean hasAttribute(String str) {
        return getExifAttribute(str) != null;
    }

    public boolean hasThumbnail() {
        return this.mHasThumbnail;
    }

    public boolean isFlipped() {
        int attributeInt = getAttributeInt(TAG_ORIENTATION, 1);
        return attributeInt == 2 || attributeInt == 7 || attributeInt == 4 || attributeInt == 5;
    }

    public boolean isThumbnailCompressed() {
        if (!this.mHasThumbnail) {
            return false;
        }
        int i16 = this.mThumbnailCompression;
        return i16 == 6 || i16 == 7;
    }

    public void resetOrientation() {
        setAttribute(TAG_ORIENTATION, Integer.toString(1));
    }

    public void rotate(int i16) {
        if (i16 % 90 != 0) {
            throw new IllegalArgumentException("degree should be a multiple of 90");
        }
        int attributeInt = getAttributeInt(TAG_ORIENTATION, 1);
        List<Integer> list = ROTATION_ORDER;
        if (list.contains(Integer.valueOf(attributeInt))) {
            int iIndexOf = (list.indexOf(Integer.valueOf(attributeInt)) + (i16 / 90)) % 4;
            iIntValue = list.get(iIndexOf + (iIndexOf < 0 ? 4 : 0)).intValue();
        } else {
            List<Integer> list2 = FLIPPED_ROTATION_ORDER;
            if (list2.contains(Integer.valueOf(attributeInt))) {
                int iIndexOf2 = (list2.indexOf(Integer.valueOf(attributeInt)) + (i16 / 90)) % 4;
                iIntValue = list2.get(iIndexOf2 + (iIndexOf2 < 0 ? 4 : 0)).intValue();
            }
        }
        setAttribute(TAG_ORIENTATION, Integer.toString(iIntValue));
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x00f9 A[Catch: all -> 0x0121, Exception -> 0x0124, TryCatch #21 {Exception -> 0x0124, all -> 0x0121, blocks: (B:209:0x00f5, B:211:0x00f9, B:213:0x010f, B:212:0x0108), top: B:271:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0108 A[Catch: all -> 0x0121, Exception -> 0x0124, TryCatch #21 {Exception -> 0x0124, all -> 0x0121, blocks: (B:209:0x00f5, B:211:0x00f9, B:213:0x010f, B:212:0x0108), top: B:271:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void saveAttributes() {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.saveAttributes():void");
    }

    public void setAltitude(double d16) {
        String str = d16 >= 0.0d ? "0" : "1";
        setAttribute(TAG_GPS_ALTITUDE, new e(Math.abs(d16)).toString());
        setAttribute(TAG_GPS_ALTITUDE_REF, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x028c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setAttribute(java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.setAttribute(java.lang.String, java.lang.String):void");
    }

    public void setDateTime(Long l16) {
        if (l16 == null) {
            throw new NullPointerException("Timestamp should not be null.");
        }
        if (l16.longValue() < 0) {
            throw new IllegalArgumentException("Timestamp should a positive value.");
        }
        String string = Long.toString(l16.longValue() % 1000);
        for (int length = string.length(); length < 3; length++) {
            string = "0" + string;
        }
        setAttribute(TAG_DATETIME, sFormatterPrimary.format(new Date(l16.longValue())));
        setAttribute(TAG_SUBSEC_TIME, string);
    }

    public void setGpsInfo(Location location) {
        if (location == null) {
            return;
        }
        setAttribute(TAG_GPS_PROCESSING_METHOD, location.getProvider());
        setLatLong(location.getLatitude(), location.getLongitude());
        setAltitude(location.getAltitude());
        setAttribute(TAG_GPS_SPEED_REF, "K");
        setAttribute(TAG_GPS_SPEED, new e((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = sFormatterPrimary.format(new Date(location.getTime())).split("\\s+", -1);
        setAttribute(TAG_GPS_DATESTAMP, strArrSplit[0]);
        setAttribute(TAG_GPS_TIMESTAMP, strArrSplit[1]);
    }

    public void setLatLong(double d16, double d17) {
        if (d16 < -90.0d || d16 > 90.0d || Double.isNaN(d16)) {
            throw new IllegalArgumentException("Latitude value " + d16 + " is not valid.");
        }
        if (d17 < -180.0d || d17 > 180.0d || Double.isNaN(d17)) {
            throw new IllegalArgumentException("Longitude value " + d17 + " is not valid.");
        }
        setAttribute(TAG_GPS_LATITUDE_REF, d16 >= 0.0d ? "N" : LATITUDE_SOUTH);
        setAttribute(TAG_GPS_LATITUDE, convertDecimalDegree(Math.abs(d16)));
        setAttribute(TAG_GPS_LONGITUDE_REF, d17 >= 0.0d ? LONGITUDE_EAST : LONGITUDE_WEST);
        setAttribute(TAG_GPS_LONGITUDE, convertDecimalDegree(Math.abs(d17)));
    }

    public double[] getLatLong() {
        String attribute = getAttribute(TAG_GPS_LATITUDE);
        String attribute2 = getAttribute(TAG_GPS_LATITUDE_REF);
        String attribute3 = getAttribute(TAG_GPS_LONGITUDE);
        String attribute4 = getAttribute(TAG_GPS_LONGITUDE_REF);
        if (attribute == null || attribute2 == null || attribute3 == null || attribute4 == null) {
            return null;
        }
        try {
            return new double[]{convertRationalLatLonToDouble(attribute, attribute2), convertRationalLatLonToDouble(attribute3, attribute4)};
        } catch (IllegalArgumentException unused) {
            String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", attribute, attribute2, attribute3, attribute4);
            return null;
        }
    }

    public ExifInterface(String str) throws Throwable {
        d[][] dVarArr = EXIF_TAGS;
        this.mAttributes = new HashMap[dVarArr.length];
        this.mAttributesOffsets = new HashSet(dVarArr.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            initForFilename(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public ExifInterface(FileDescriptor fileDescriptor) throws Throwable {
        boolean z16;
        FileInputStream fileInputStream;
        Throwable th6;
        d[][] dVarArr = EXIF_TAGS;
        this.mAttributes = new HashMap[dVarArr.length];
        this.mAttributesOffsets = new HashSet(dVarArr.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            this.mAssetInputStream = null;
            this.mFilename = null;
            if (isSeekableFD(fileDescriptor)) {
                this.mSeekableFileDescriptor = fileDescriptor;
                try {
                    fileDescriptor = g.b(fileDescriptor);
                    z16 = true;
                } catch (Exception e16) {
                    throw new IOException("Failed to duplicate file descriptor", e16);
                }
            } else {
                this.mSeekableFileDescriptor = null;
                z16 = false;
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
            } catch (Throwable th7) {
                fileInputStream = null;
                th6 = th7;
            }
            try {
                loadAttributes(fileInputStream);
                i.b(fileInputStream);
                if (z16) {
                    try {
                        g.a(fileDescriptor);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            } catch (Throwable th8) {
                th6 = th8;
                i.b(fileInputStream);
                if (z16) {
                    try {
                        g.a(fileDescriptor);
                    } catch (Exception unused2) {
                    }
                }
                throw th6;
            }
        }
        throw new NullPointerException("fileDescriptor cannot be null");
    }

    public ExifInterface(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ExifInterface(java.io.InputStream r4, int r5) throws java.lang.Throwable {
        /*
            r3 = this;
            r3.<init>()
            androidx.exifinterface.media.d[][] r0 = androidx.exifinterface.media.ExifInterface.EXIF_TAGS
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r3.mAttributes = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r0.length
            r1.<init>(r0)
            r3.mAttributesOffsets = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r3.mExifByteOrder = r0
            if (r4 == 0) goto L68
            r0 = 0
            r3.mFilename = r0
            r1 = 1
            if (r5 != r1) goto L20
            r5 = r1
            goto L21
        L20:
            r5 = 0
        L21:
            if (r5 == 0) goto L3a
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream
            byte[] r2 = androidx.exifinterface.media.ExifInterface.IDENTIFIER_EXIF_APP1
            int r2 = r2.length
            r5.<init>(r4, r2)
            boolean r4 = isExifDataOnly(r5)
            if (r4 != 0) goto L32
            return
        L32:
            r3.mIsExifDataOnly = r1
            r3.mAssetInputStream = r0
            r3.mSeekableFileDescriptor = r0
            r4 = r5
            goto L64
        L3a:
            boolean r5 = r4 instanceof android.content.res.AssetManager.AssetInputStream
            if (r5 == 0) goto L46
            r5 = r4
            android.content.res.AssetManager$AssetInputStream r5 = (android.content.res.AssetManager.AssetInputStream) r5
            r3.mAssetInputStream = r5
            r3.mSeekableFileDescriptor = r0
            goto L64
        L46:
            boolean r5 = r4 instanceof java.io.FileInputStream
            if (r5 == 0) goto L60
            r5 = r4
            java.io.FileInputStream r5 = (java.io.FileInputStream) r5
            java.io.FileDescriptor r1 = r5.getFD()
            boolean r1 = isSeekableFD(r1)
            if (r1 == 0) goto L60
            r3.mAssetInputStream = r0
            java.io.FileDescriptor r5 = r5.getFD()
            r3.mSeekableFileDescriptor = r5
            goto L64
        L60:
            r3.mAssetInputStream = r0
            r3.mSeekableFileDescriptor = r0
        L64:
            r3.loadAttributes(r4)
            return
        L68:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "inputStream cannot be null"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.<init>(java.io.InputStream, int):void");
    }
}
